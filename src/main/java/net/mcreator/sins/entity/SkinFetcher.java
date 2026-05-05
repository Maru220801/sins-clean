package net.mcreator.sins.entity;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.properties.Property;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/**
 * Загружает текстуры скина игрока из Mojang API
 * Кэширует результаты чтобы не спамить API
 */
public class SkinFetcher {

    // Кэш: UUID игрока -> Property с текстурами (или null)
    private static final Map<UUID, Property> skinCache = new ConcurrentHashMap<>();
    
    // Кэш: имя игрока -> UUID (для offline mode)
    private static final Map<String, UUID> uuidCache = new ConcurrentHashMap<>();
    
    // Таймаут для HTTP запросов (мс)
    private static final int TIMEOUT = 5000;

    /**
     * Асинхронно загружает скин и вызывает callback с результатом
     * 
     * @param playerUUID UUID игрока
     * @param playerName Имя игрока (для fallback через имя)
     * @param callback   Вызывается с Property текстур или null
     */
    public static void fetchSkinAsync(UUID playerUUID, String playerName, 
                                       Consumer<Property> callback) {
        // Проверяем кэш
        if (skinCache.containsKey(playerUUID)) {
            callback.accept(skinCache.get(playerUUID));
            return;
        }
        
        CompletableFuture.runAsync(() -> {
            Property result = null;
            
            // Способ 1: По UUID напрямую
            result = fetchByUUID(playerUUID);
            
            // Способ 2: По имени (если UUID не сработал, возможно offline mode)
            if (result == null && playerName != null) {
                System.out.println("[SkinFetcher] UUID lookup failed, trying by name: " + playerName);
                UUID mojangUUID = fetchUUIDByName(playerName);
                if (mojangUUID != null) {
                    result = fetchByUUID(mojangUUID);
                }
            }
            
            // Кэшируем результат (даже null чтобы не повторять неудачные запросы)
            skinCache.put(playerUUID, result);
            
            // Вызываем callback
            final Property finalResult = result;
            callback.accept(finalResult);
        });
    }

    /**
     * Загружает текстуры скина по UUID через Mojang Session API
     */
    private static Property fetchByUUID(UUID uuid) {
        try {
            String uuidStr = uuid.toString().replace("-", "");
            String urlStr = "https://sessionserver.mojang.com/session/minecraft/profile/" 
                + uuidStr + "?unsigned=false";
            
            System.out.println("[SkinFetcher] Fetching skin from: " + urlStr);
            
            URL url = URI.create(urlStr).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(TIMEOUT);
            conn.setReadTimeout(TIMEOUT);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "MinecraftMod/1.0");
            
            int responseCode = conn.getResponseCode();
            System.out.println("[SkinFetcher] Response code: " + responseCode);
            
            if (responseCode != 200) {
                conn.disconnect();
                return null;
            }
            
            JsonObject json = JsonParser.parseReader(
                new InputStreamReader(conn.getInputStream())
            ).getAsJsonObject();
            
            conn.disconnect();
            
            if (!json.has("properties")) {
                System.out.println("[SkinFetcher] No properties in response");
                return null;
            }
            
            for (JsonElement propElem : json.getAsJsonArray("properties")) {
                JsonObject prop = propElem.getAsJsonObject();
                String name = prop.get("name").getAsString();
                
                if ("textures".equals(name)) {
                    String value = prop.get("value").getAsString();
                    String signature = prop.has("signature") 
                        ? prop.get("signature").getAsString() 
                        : null;
                    
                    System.out.println("[SkinFetcher] Found textures! Value length: " 
                        + value.length());
                    
                    if (signature != null) {
                        return new Property("textures", value, signature);
                    } else {
                        return new Property("textures", value);
                    }
                }
            }
            
            System.out.println("[SkinFetcher] No textures property found in response");
            return null;
            
        } catch (Exception e) {
            System.out.println("[SkinFetcher] Error fetching by UUID: " + e.getMessage());
            return null;
        }
    }

    /**
     * Получает UUID игрока по имени через Mojang API
     */
    private static UUID fetchUUIDByName(String name) {
        // Проверяем кэш
        if (uuidCache.containsKey(name)) {
            return uuidCache.get(name);
        }
        
        try {
            String urlStr = "https://api.mojang.com/users/profiles/minecraft/" + name;
            
            System.out.println("[SkinFetcher] Fetching UUID for name: " + name);
            
            URL url = URI.create(urlStr).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(TIMEOUT);
            conn.setReadTimeout(TIMEOUT);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "MinecraftMod/1.0");
            
            int responseCode = conn.getResponseCode();
            
            if (responseCode != 200) {
                System.out.println("[SkinFetcher] Name lookup failed, code: " + responseCode);
                conn.disconnect();
                return null;
            }
            
            JsonObject json = JsonParser.parseReader(
                new InputStreamReader(conn.getInputStream())
            ).getAsJsonObject();
            
            conn.disconnect();
            
            if (!json.has("id")) {
                return null;
            }
            
            String rawUUID = json.get("id").getAsString();
            // Добавляем дефисы: 12345678-1234-1234-1234-123456789012
            String formatted = rawUUID.replaceFirst(
                "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})",
                "$1-$2-$3-$4-$5"
            );
            
            UUID uuid = UUID.fromString(formatted);
            uuidCache.put(name, uuid);
            
            System.out.println("[SkinFetcher] Found UUID: " + uuid + " for " + name);
            return uuid;
            
        } catch (Exception e) {
            System.out.println("[SkinFetcher] Error fetching UUID by name: " + e.getMessage());
            return null;
        }
    }

    /**
     * Очищает кэш (например при выходе игрока)
     */
    public static void clearCache(UUID playerUUID) {
        skinCache.remove(playerUUID);
    }

    /**
     * Полная очистка кэша
     */
    public static void clearAllCache() {
        skinCache.clear();
        uuidCache.clear();
    }
}