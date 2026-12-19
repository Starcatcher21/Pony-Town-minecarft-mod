package com.github.starcatcher21.ponycraft;

public interface CustomRenderState {
    String ponytown$getUuid();
    int ponytown$airTime();
    boolean ponytown$isOnGround();
    boolean ponytown$isCreative();
    void ponytown$setUuid(String uuid);
    void ponytown$setAirTIme(int airTime);
    void ponytown$setOnGround(boolean isOnGround);
    void ponytown$setCreative(boolean isCreative);
}
