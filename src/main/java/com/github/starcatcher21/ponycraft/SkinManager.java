package com.github.starcatcher21.ponycraft;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
//? if neoforge {
/*import net.neoforged.fml.loading.FMLPaths;
*///? }

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class SkinManager {
    public static final Map<String, PonySkin> CACHE = new ConcurrentHashMap<>();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File configFile;

    public static void init() {
        init(resolveConfigDir());
    }

    public static void init(Path configDir) {
        configFile = configDir.resolve("ponycraft_skins.json").toFile();
        loadSkins();
    }

    private static Path resolveConfigDir() {
        //? fabric {
        return net.fabricmc.loader.api.FabricLoader.getInstance().getConfigDir();
        //?} else {
        /*return FMLPaths.CONFIGDIR.get();
        *///?}
    }

    public static void loadSkins() {
        if (configFile == null) {
            return;
        }
        if (!configFile.exists()) {
            saveSkins();
            return;
        }
        try (FileReader reader = new FileReader(configFile, StandardCharsets.UTF_8)) {
            Type type = new TypeToken<Map<String, PonySkin>>() {}.getType();
            Map<String, PonySkin> loaded = GSON.fromJson(reader, type);
            if (loaded != null) {
                CACHE.clear();
                CACHE.putAll(loaded);
            }
        } catch (IOException e) {
            PonyCraft.LOGGER.error("Failed to load server pony skins", e);
        }
    }

    public static void saveSkins() {
        if (configFile == null) {
            return;
        }
        try {
            File parent = configFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try (FileWriter writer = new FileWriter(configFile, StandardCharsets.UTF_8)) {
                GSON.toJson(CACHE, writer);
            }
        } catch (IOException e) {
            PonyCraft.LOGGER.error("Failed to save server pony skins", e);
        }
    }

    public static PonySkin getOrCreate(String uuid) {
        return CACHE.computeIfAbsent(uuid, k -> Globals.DefaultPony());
    }

    public static String skinToBase64(PonySkin skin) {
        try {
            String json = GSON.toJson(skin);
            ByteArrayOutputStream obj = new ByteArrayOutputStream();
            try (GZIPOutputStream gzip = new GZIPOutputStream(obj)) {
                gzip.write(json.getBytes(StandardCharsets.UTF_8));
            }
            return Base64.getEncoder().encodeToString(obj.toByteArray());
        } catch (Exception e) {
            PonyCraft.LOGGER.error("Failed to compress skin to Base64", e);
            String json = GSON.toJson(skin);
            return Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));
        }
    }

    public static PonySkin skinFromBase64(String base64) throws Exception {
        byte[] bytes = Base64.getDecoder().decode(base64);
        try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
             GZIPInputStream gzip = new GZIPInputStream(bais);
             InputStreamReader reader = new InputStreamReader(gzip, StandardCharsets.UTF_8)) {
            return GSON.fromJson(reader, PonySkin.class);
        }
    }
}