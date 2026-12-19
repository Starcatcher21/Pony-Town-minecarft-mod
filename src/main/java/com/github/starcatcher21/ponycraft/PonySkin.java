package com.github.starcatcher21.ponycraft;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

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
    private int cutiemarkRevision;

    public byte[] getCutiemarkBytes() {
        return cutiemarkBytes;
    }

    public void setCutiemarkBytes(byte[] cutiemarkBytes) {
        this.cutiemarkBytes = cutiemarkBytes;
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

    public void setCutiemarkFromImage(UUID playerUuid, NativeImage image) {
        clearCutiemarkTexture();
        if (playerUuid == null || image == null) {
            this.cutiemarkBytes = null;
            return;
        }

        try {
            this.cutiemarkBytes = image.getPixelBytes().array();
        } catch (Exception e) {
            this.cutiemarkBytes = null;
        }

        cutiemarkRevision++;
        String safeUuid = playerUuid.toString().toLowerCase(Locale.ROOT).replace('-', '_');
        Identifier id = Identifier.fromNamespaceAndPath(
            PonyCraft.MOD_ID,
            "dynamic/cutiemark/" + safeUuid + "_v" + cutiemarkRevision
        );

        DynamicTexture dynamicTexture = new DynamicTexture(
            () -> PonyCraft.MOD_ID + "_cutiemark_" + safeUuid + "_v" + cutiemarkRevision,
            image
        );
        dynamicTexture.upload();
        Minecraft.getInstance().getTextureManager().register(id, dynamicTexture);
        this.cutiemarkTextureId = id;
    }

    public void clearCutiemarkTexture() {
        if (cutiemarkTextureId != null) {
            Minecraft.getInstance().getTextureManager().release(cutiemarkTextureId);
            cutiemarkTextureId = null;
        }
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
