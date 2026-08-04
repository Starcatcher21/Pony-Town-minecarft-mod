package com.github.starcatcher21.ponytown;

public class PonySkin {
    public int BodyColor;
    public int ManeColor;
    public int ManeVariant;
    public int TailColor;
    public int TailVariant;
    public int EyeColor;
    public int EyeVariant;
    public int PupilColor;
    public int PupilVariant;
    public int BodyPatterns;
    public int BodyPatternsColors;

    public PonySkin(int bodyColor, int maneColor, int tailColor, int eyeColor, int pupilColor, int maneVariant, int tailVariant, int eyeVariant, int pupilVariant, int bodyPatterns, int bodyPatternsColors) {
        BodyColor = bodyColor;
        ManeColor = maneColor;
        TailColor = tailColor;
        ManeVariant = maneVariant;
        TailVariant = tailVariant;
        EyeVariant = eyeVariant;
        EyeColor = eyeColor;
        PupilColor = pupilColor;
        PupilVariant = pupilVariant;
        BodyPatterns = bodyPatterns;
        BodyPatternsColors = bodyPatternsColors;
    }
}
