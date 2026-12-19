package com.github.starcatcher21.ponycraft;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class CutiemarkTextureCache {
    private static final Map<String, Entry> CACHE = new ConcurrentHashMap<>();
    private static int counter = 0;

    private CutiemarkTextureCache() {}

    private record Entry(Identifier id, int hash) {}

    public static Identifier getOrCreate(String uuid, byte[] bytes) {
        if (bytes == null || bytes.length == 0) return null;

        int hash = Arrays.hashCode(bytes);
        Entry existing = CACHE.get(uuid);
        if (existing != null && existing.hash == hash) {
            return existing.id;
        }

        if (existing != null) {
            try {
                Minecraft.getInstance().getTextureManager().release(existing.id);
            } catch (Exception ignored) {}
            CACHE.remove(uuid);
        }

        NativeImage image = decode(bytes);
        if (image == null) return null;

        DynamicTexture texture = new DynamicTexture(() -> uuid + "_cutiemark",image);
        Identifier id = Identifier.fromNamespaceAndPath(
                PonyCraft.MOD_ID,
                "cutiemark/" + uuid.replace("-", "") + "_" + (counter++)
        );
        Minecraft.getInstance().getTextureManager().register(id, texture);
        CACHE.put(uuid, new Entry(id, hash));
        return id;
    }

    private static NativeImage decode(byte[] bytes) {
        if (bytes == null || bytes.length == 0) return null;

        try {
            NativeImage png = NativeImage.read(new ByteArrayInputStream(bytes));
            if (png != null) return png;
        } catch (Exception ignored) {
        }

        if (bytes.length == 16 * 16 * 4) {
            NativeImage raw = new NativeImage(16, 16, false);
            int i = 0;
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    int r = bytes[i++] & 0xFF;   // ← was misnamed "a"
                    int g = bytes[i++] & 0xFF;   // ← was misnamed "b"
                    int b = bytes[i++] & 0xFF;   // ← was misnamed "g"
                    int a = bytes[i++] & 0xFF;   // ← was misnamed "r"
                    raw.setPixel(x, y, (a << 24) | (b << 16) | (g << 8) | r);
                }
            }
            return raw;
        }
        return null;
    }
    public static void invalidate(String uuid) {
        Entry e = CACHE.remove(uuid);
        if (e != null) {
            try {
                Minecraft.getInstance().getTextureManager().release(e.id);
            } catch (Exception ignored) {}
        }
    }
}