package uz.fazik.soft;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class FazikConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final Path CONFIG_DIR = FabricLoader.getInstance().getConfigDir().resolve("fazik_soft");
    public static final Path JSON_PATH = CONFIG_DIR.resolve("fazik_soft_config.json");
    public static final Path CFG_PATH = CONFIG_DIR.resolve("fazik_soft.cfg");

    public static String serverIp = "play.fazik.uz";
    public static int accentColor = 0xFF8B5CF6;
    public static final Map<String, Boolean> MODULES = new LinkedHashMap<>();

    static {
        MODULES.put("FazikWatermark", true);
        MODULES.put("PotionHUD", true);
        MODULES.put("BiomeCoords", true);
        MODULES.put("FullBright", true);
        MODULES.put("ToggleSprint", true);
        MODULES.put("ArmorHUD", true);
        MODULES.put("FPSBoost", true);
        MODULES.put("Notifications", true);
    }

    public static boolean isEnabled(String name) {
        return MODULES.getOrDefault(name, false);
    }

    public static void toggle(String name) {
        MODULES.put(name, !isEnabled(name));
        save();
    }

    public static void load() {
        try {
            Files.createDirectories(CONFIG_DIR);
            if (Files.exists(JSON_PATH)) {
                String raw = Files.readString(JSON_PATH, StandardCharsets.UTF_8);
                JsonObject obj = GSON.fromJson(raw, JsonObject.class);
                if (obj != null && obj.has("modules")) {
                    JsonArray arr = obj.getAsJsonArray("modules");
                    for (JsonElement el : arr) {
                        JsonObject m = el.getAsJsonObject();
                        if (m.has("name") && m.has("enabled")) {
                            MODULES.put(m.get("name").getAsString(), m.get("enabled").getAsBoolean());
                        }
                    }
                }
            } else {
                save();
            }
        } catch (IOException ignored) {
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_DIR);
            StringBuilder cfg = new StringBuilder();
            cfg.append("# FAZIK_SOFT (.cfg) — Bansiz Rasmiy Klient\n");
            cfg.append("server_ip=").append(serverIp).append("\n");
            for (Map.Entry<String, Boolean> e : MODULES.entrySet()) {
                cfg.append(e.getKey()).append(".enabled=").append(e.getValue()).append("\n");
            }
            Files.writeString(CFG_PATH, cfg.toString(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }
}
