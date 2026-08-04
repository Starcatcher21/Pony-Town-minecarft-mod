package com.github.starcatcher21.ponytown;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class SkinManager {
    public static final Map<String, PonySkin> CACHE = new ConcurrentHashMap<>();
    public static final Map<String, String> CLIENT_PRESETS = new HashMap<>(); // Store presets as Name -> Base64

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File configFile;
    private static File clientPresetsFile;

    public static void init() {
        Path configDir = FabricLoader.getInstance().getConfigDir();
        configFile = configDir.resolve("ponytown_skins.json").toFile();
        clientPresetsFile = configDir.resolve("ponytown_presets.json").toFile();
        loadSkins();
        loadClientPresets();
    }

    // --- Server Skins Cache Management ---
    public static void loadSkins() {
        if (!configFile.exists()) {
            saveSkins();
            return;
        }

        try (FileReader reader = new FileReader(configFile)) {
            Map<String, PonySkin> loaded = GSON.fromJson(reader, new TypeToken<Map<String, PonySkin>>(){}.getType());
            if (loaded != null) {
                CACHE.clear();
                CACHE.putAll(loaded);
            }
        } catch (IOException e) {
            PonyTown.LOGGER.error("Failed to load server pony skins", e);
        }
    }

    public static void saveSkins() {
        try {
            if (!configFile.getParentFile().exists()) {
                configFile.getParentFile().mkdirs();
            }
            try (FileWriter writer = new FileWriter(configFile)) {
                GSON.toJson(CACHE, writer);
            }
        } catch (IOException e) {
            PonyTown.LOGGER.error("Failed to save server pony skins", e);
        }
    }

    public static PonySkin getOrCreate(String uuid) {
        return CACHE.computeIfAbsent(uuid, k -> Globals.DefaultPony());
    }

    // --- Client Base64 Presets Management ---
    public static void loadClientPresets() {
        if (!clientPresetsFile.exists()) {
            saveClientPresets();
            return;
        }

        try (FileReader reader = new FileReader(clientPresetsFile)) {
            Map<String, String> loaded = GSON.fromJson(reader, new TypeToken<Map<String, String>>(){}.getType());
            if (loaded != null) {
                CLIENT_PRESETS.clear();
                CLIENT_PRESETS.putAll(loaded);
            }
        } catch (IOException e) {
            PonyTown.LOGGER.error("Failed to load client pony presets", e);
        }
    }

    public static void saveClientPresets() {
        try {
            if (!clientPresetsFile.getParentFile().exists()) {
                clientPresetsFile.getParentFile().mkdirs();
            }
            try (FileWriter writer = new FileWriter(clientPresetsFile)) {
                GSON.toJson(CLIENT_PRESETS, writer);
            }
        } catch (IOException e) {
            PonyTown.LOGGER.error("Failed to save client pony presets", e);
        }
    }

    /** Serializes a PonySkin instance into a GZIP-compressed, Base64-encoded String */
    public static String skinToBase64(PonySkin skin) {
        try {
            String json = GSON.toJson(skin);
            ByteArrayOutputStream obj = new ByteArrayOutputStream();
            try (GZIPOutputStream gzip = new GZIPOutputStream(obj)) {
                gzip.write(json.getBytes(StandardCharsets.UTF_8));
            }
            return Base64.getEncoder().encodeToString(obj.toByteArray());
        } catch (Exception e) {
            PonyTown.LOGGER.error("Failed to compress skin to Base64", e);
            String json = GSON.toJson(skin);
            return Base64.getEncoder().encodeToString(json.getBytes());
        }
    }

    /** Decodes and decompresses a GZIP-compressed, Base64-encoded String back into a PonySkin object */
    public static PonySkin skinFromBase64(String base64) throws Exception {
        byte[] bytes = Base64.getDecoder().decode(base64);
        try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
             GZIPInputStream gzip = new GZIPInputStream(bais);
             InputStreamReader reader = new InputStreamReader(gzip, StandardCharsets.UTF_8)) {
            return GSON.fromJson(reader, PonySkin.class);
        }
    }
}