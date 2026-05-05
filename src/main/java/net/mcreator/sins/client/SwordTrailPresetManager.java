package net.mcreator.sins.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3f;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class SwordTrailPresetManager {
    private static final Logger LOGGER = LogManager.getLogger("sins-photon-trails");

    // DEFAULT: x=0/16, y=6/16, z=-10/16
    private static final Preset DEFAULT = new Preset(
            0.0 / 16.0,
            6.0 / 16.0,
            -10.0 / 16.0,
            0f, 0f, 0f,
            1f, 1f, 1f
    );

    public record Preset(
            double x, double y, double z,
            float rotX, float rotY, float rotZ,
            float scaleX, float scaleY, float scaleZ
    ) {
        public Vector3f scaleVec() {
            return new Vector3f(scaleX, scaleY, scaleZ);
        }
    }

    private static final Map<ResourceLocation, Preset> CACHE = new HashMap<>();
    private static final Set<ResourceLocation> NOT_FOUND = new HashSet<>();

    private SwordTrailPresetManager() {}

    public static Preset get(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return DEFAULT;

        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (itemId == null) return DEFAULT;

        Preset cached = CACHE.get(itemId);
        if (cached != null) return cached;

        if (NOT_FOUND.contains(itemId)) return DEFAULT;

        Preset loaded = loadPresetForItem(itemId);
        if (loaded != null) {
            CACHE.put(itemId, loaded);
            LOGGER.info("Loaded trail preset for item={} preset={}", itemId, loaded);
            return loaded;
        } else {
            NOT_FOUND.add(itemId);
            LOGGER.warn("No trail preset for item={} (using DEFAULT). Expected file: {}", itemId, expectedPathFor(itemId));
            return DEFAULT;
        }
    }

    private static String expectedPathFor(ResourceLocation itemId) {
        // одна папка:
        // sins:* -> data/sins/sword_trails/<path>.json
        // другие -> data/sins/sword_trails/<ns>__<path>.json
        if ("sins".equals(itemId.getNamespace())) {
            return "data/sins/sword_trails/" + itemId.getPath() + ".json";
        } else {
            return "data/sins/sword_trails/" + itemId.getNamespace() + "__" + itemId.getPath() + ".json";
        }
    }

    private static Preset loadPresetForItem(ResourceLocation itemId) {
        String path = expectedPathFor(itemId);

        try (InputStream in = SwordTrailPresetManager.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) return null;

            try (InputStreamReader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
                return parsePreset(root);
            }
        } catch (Throwable t) {
            LOGGER.error("Failed to read preset file for item={} path={} err={}", itemId, path, t.toString());
            return null;
        }
    }

    private static Preset parsePreset(JsonObject root) {
        // x/y/z в пикселях -> /16
        double x = getDouble(root, "x", DEFAULT.x() * 16.0) / 16.0;
        double y = getDouble(root, "y", DEFAULT.y() * 16.0) / 16.0;
        double z = getDouble(root, "z", DEFAULT.z() * 16.0) / 16.0;

        float rx = (float) getDouble(root, "rotX", DEFAULT.rotX());
        float ry = (float) getDouble(root, "rotY", DEFAULT.rotY());
        float rz = (float) getDouble(root, "rotZ", DEFAULT.rotZ());

        float sx, sy, sz;
        if (root != null && root.has("scale")) {
            float s = (float) root.get("scale").getAsDouble();
            sx = sy = sz = s;
        } else {
            sx = (float) getDouble(root, "scaleX", DEFAULT.scaleX());
            sy = (float) getDouble(root, "scaleY", DEFAULT.scaleY());
            sz = (float) getDouble(root, "scaleZ", DEFAULT.scaleZ());
        }

        return new Preset(x, y, z, rx, ry, rz, sx, sy, sz);
    }

    private static double getDouble(JsonObject o, String key, double def) {
        return (o != null && o.has(key)) ? o.get(key).getAsDouble() : def;
    }
}