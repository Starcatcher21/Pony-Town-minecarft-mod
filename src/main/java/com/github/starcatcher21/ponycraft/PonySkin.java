package com.github.starcatcher21.ponycraft;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;

public class PonySkin {
    public int BodyColor;
    public int ManeColor;
    public int ManeColor2;
    public int ManeVariant;
    public int TailColor;
    public int TailVariant;
    public int EyeColor;
    public int EyeVariant;
    public int PupilColor;
    public int PupilVariant;
    public int BodyPatterns;
    public int BodyPatternsColors;
    public int BackManeVariant;
    public int BackManeColor;
    public int HoofVariant;
    public int HoofColor;
    public int WingsVariant;
    public int WingsColor;
    public int WingsColor2;
    public int HornVariant;
    public int HornColor;
    public int HornColor2;

    private byte[] cutiemarkBytes;
    private Identifier cutiemarkTextureId;

    public byte[] getCutiemarkBytes() {
        return this.cutiemarkBytes;
    }

    public void setCutiemarkBytes(byte[] bytes) {
        this.cutiemarkBytes = bytes;
    }

    public PonySkin(int bodyColor, int maneColor, int maneColor2, int tailColor, int eyeColor, int pupilColor, int maneVariant, int tailVariant, int eyeVariant, int pupilVariant, int bodyPatterns, int bodyPatternsColors, int backMainVariant, int backMainColor, int hoofVariant, int hoofColor, int wingsVariant, int wingsColor, int wingsColor2, int hornVariant, int hornColor, int hornColor2) {
        BodyColor = bodyColor;
        ManeColor = maneColor;
        ManeColor2 = maneColor2;
        TailColor = tailColor;
        ManeVariant = maneVariant;
        TailVariant = tailVariant;
        EyeVariant = eyeVariant;
        EyeColor = eyeColor;
        PupilColor = pupilColor;
        PupilVariant = pupilVariant;
        BodyPatterns = bodyPatterns;
        BodyPatternsColors = bodyPatternsColors;
        BackManeVariant = backMainVariant;
        BackManeColor = backMainColor;
        HoofVariant = hoofVariant;
        HoofColor = hoofColor;
        WingsVariant = wingsVariant;
        WingsColor = wingsColor;
        WingsColor2 = wingsColor2;
        HornVariant = hornVariant;
        HornColor = hornColor;
        HornColor2 = hornColor2;
    }

    public Identifier getCutiemarkTextureId() {
    return cutiemarkTextureId;
    }

    public void setCutiemarkFromImage(UUID uuid, NativeImage image) {
        try {
            //? if >=26.2 {
            java.nio.ByteBuffer buf = image.getPixelBytes();
            buf.rewind();
            byte[] bytes = new byte[buf.remaining()];
            buf.get(bytes);
            this.cutiemarkBytes = bytes;
            //?} else {
            /*this.cutiemarkBytes = pixelsToBytes(image.getPixelsABGR(), image.getWidth(), image.getHeight());
            *///?}
        } catch (Exception e) {
            PonyCraft.LOGGER.error("Failed to copy cutiemark pixels", e);
            this.cutiemarkBytes = null;
        }
    }

    private static byte[] pixelsToBytes(int[] pixels, int width, int height) {
        byte[] bytes = new byte[width * height * 4];
        int i = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int abgr = pixels[y * width + x];
                bytes[i++] = (byte) ( abgr        & 0xFF); // R
                bytes[i++] = (byte) ((abgr >>  8) & 0xFF); // G
                bytes[i++] = (byte) ((abgr >> 16) & 0xFF); // B
                bytes[i++] = (byte) ((abgr >> 24) & 0xFF); // A
            }
        }
        return bytes;
    }

    public void clearCutiemarkTexture() {
        if (cutiemarkTextureId != null) {
            Minecraft.getInstance().getTextureManager().release(cutiemarkTextureId);
            cutiemarkTextureId = null;
        }
    }

    public static NativeImage decodeCutiemark(byte[] bytes) {
        if (bytes == null || bytes.length == 0) return null;
        try {
            NativeImage png = NativeImage.read(new java.io.ByteArrayInputStream(bytes));
            if (png != null) return png;
        } catch (Exception ignored) {}
        if (bytes.length == 16 * 16 * 4) {
            NativeImage raw = new NativeImage(16, 16, false);
            int i = 0;
            for (int y = 0; y < 16; y++)
                for (int x = 0; x < 16; x++) {
                    int r = bytes[i++] & 0xFF;
                    int g = bytes[i++] & 0xFF;
                    int b = bytes[i++] & 0xFF;
                    int a = bytes[i++] & 0xFF;
                    raw.setPixel(x, y, (a << 24) | (b << 16) | (g << 8) | r);
                }
            return raw;
        }
        return null;
    }


    public static boolean isManeHaveColor(int maneVariant) {
        if (maneVariant == 6) return false;
        return true;
    }
    public static boolean isManeHaveSecondColor(int maneVariant) {
        if (maneVariant == 5) return true;
        if (maneVariant == 2) return true;
        if (maneVariant == 3) return true;
        return false;
    }
    public static boolean isTailHaveColor(int tailVariant) {
        if (tailVariant == 4) return false;
        return true;
    }
    public static boolean isTailHaveSecondColor(int tailVariant) {
        return false;
    }
    public static boolean isWingsHaveColor(int wingVariant) {
        if (wingVariant == 0) return false;
        return true;
    }
    public static boolean isWingsHaveSecondColor(int wingVariant) {
        if (wingVariant == 1) return true;
        if (wingVariant == 2) return true;
        return false;
    }

    public static boolean isHornHaveColor(int hornVariant) {
        if (hornVariant == 0) return false;
        return true;
    }
    public static boolean isHornHaveSecondColor(int hornVariant) {
        if (hornVariant == 1) return true;
        if (hornVariant == 2) return true;
        return false;
    }
}
