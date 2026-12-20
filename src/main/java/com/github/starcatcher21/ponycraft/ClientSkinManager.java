package com.github.starcatcher21.ponycraft;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

//? fabric {
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
//?} else {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.fml.loading.FMLPaths;
*///?}

//? fabric {
@Environment(EnvType.CLIENT)
//?} else {
/*@OnlyIn(Dist.CLIENT)
*///?}
public class ClientSkinManager {
    public static final Map<String, String> CLIENT_PRESETS = new HashMap<>();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File clientPresetsFile;

    public static void init() {
        Path configDir;
        //? fabric {
        if (FabricLoader.getInstance().getEnvironmentType() != EnvType.CLIENT) {
            return;
        }
        configDir = FabricLoader.getInstance().getConfigDir();
        //?} else {
        /*configDir = FMLPaths.CONFIGDIR.get();
        *///?}
        clientPresetsFile = configDir.resolve("ponycraft_presets.json").toFile();
        loadClientPresets();
    }

    public static void loadClientPresets() {
        if (clientPresetsFile == null) {
            return;
        }
        if (!clientPresetsFile.exists()) {
            saveClientPresets();
            return;
        }
        try (FileReader reader = new FileReader(clientPresetsFile, StandardCharsets.UTF_8)) {
            Map<String, String> loaded = GSON.fromJson(reader, Map.class);
            if (loaded != null) {
                CLIENT_PRESETS.clear();
                CLIENT_PRESETS.putAll(loaded);
            }
        } catch (IOException e) {
            PonyCraft.LOGGER.error("Failed to load client pony presets", e);
        }
    }

    public static void saveClientPresets() {
        if (clientPresetsFile == null) {
            return;
        }
        try {
            File parent = clientPresetsFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try (FileWriter writer = new FileWriter(clientPresetsFile, StandardCharsets.UTF_8)) {
                GSON.toJson(CLIENT_PRESETS, writer);
            }
        } catch (IOException e) {
            PonyCraft.LOGGER.error("Failed to save client pony presets", e);
        }
    }

    public static void savePreset(String name, PonySkin skin) {
        CLIENT_PRESETS.put(name, SkinManager.skinToBase64(skin));
        saveClientPresets();
    }

    public static PonySkin loadPreset(String name) throws Exception {
        String base64 = CLIENT_PRESETS.get(name);
        if (base64 == null) {
            return null;
        }
        return SkinManager.skinFromBase64(base64);
    }
}