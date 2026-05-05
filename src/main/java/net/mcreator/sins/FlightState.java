package net.mcreator.sins;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class FlightState {
    
    // Серверные состояния
    private static final Map<UUID, Boolean> flyingMap = new ConcurrentHashMap<>();
    private static final Map<UUID, Boolean> boostingMap = new ConcurrentHashMap<>();
    
    // Клиентские состояния
    private static boolean clientFlying = false;
    private static boolean clientBoosting = false;

    // ══════════════════════════════════════════════════════════
    //  СЕРВЕРНАЯ СТОРОНА
    // ══════════════════════════════════════════════════════════
    
    public static boolean isFlying(UUID uuid) {
        return flyingMap.getOrDefault(uuid, false);
    }

    public static void setFlying(UUID uuid, boolean value) {
        flyingMap.put(uuid, value);
    }

    public static boolean isBoosting(UUID uuid) {
        return boostingMap.getOrDefault(uuid, false);
    }

    public static void setBoosting(UUID uuid, boolean value) {
        boostingMap.put(uuid, value);
    }

    public static void remove(UUID uuid) {
        flyingMap.remove(uuid);
        boostingMap.remove(uuid);
    }
    
    // ══════════════════════════════════════════════════════════
    //  КЛИЕНТСКАЯ СТОРОНА
    // ══════════════════════════════════════════════════════════
    
    public static boolean isClientFlying() {
        return clientFlying;
    }
    
    public static void setClientFlying(boolean value) {
        clientFlying = value;
    }
    
    public static boolean isClientBoosting() {
        return clientBoosting;
    }
    
    public static void setClientBoosting(boolean value) {
        clientBoosting = value;
    }
    
    public static void resetClient() {
        clientFlying = false;
        clientBoosting = false;
    }
}