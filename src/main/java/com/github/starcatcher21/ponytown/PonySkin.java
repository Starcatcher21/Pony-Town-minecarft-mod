package com.github.starcatcher21.ponytown;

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

    public PonySkin(int bodyColor, int maneColor, int maneColor2, int tailColor, int eyeColor, int pupilColor, int maneVariant, int tailVariant, int eyeVariant, int pupilVariant, int bodyPatterns, int bodyPatternsColors, int backMainVariant, int backMainColor, int hoofVariant, int hoofColor, int wingsVariant, int wingsColor, int wingsColor2) {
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
    }
    public static boolean isManeHaveColor(int maneVariant) {
        return true;
    }
    public static boolean isManeHaveSecondColor(int maneVariant) {
        if (maneVariant == 5) return true;
        if (maneVariant == 2) return true;
        if (maneVariant == 3) return true;
        return false;
    }
    public static boolean isWingsHaveColor(int wingVariant) {
        if (wingVariant == 0) return false;
        return true;
    }
    public static boolean isWingsHaveSecondColor(int wingVariant) {
        if (wingVariant == 1) return true;
        return false;
    }
}
