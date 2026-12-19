package com.github.starcatcher21.ponycraft.models;

import com.github.starcatcher21.ponycraft.PonyCraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayers {
    public static final ModelLayerLocation PLAYER_TAIL = register("player", "tail");
    public static final ModelLayerLocation PLAYER_MANE = register("player", "mane");
    public static final ModelLayerLocation PLAYER_EYE_RIGHT = register("player", "eye_right");
    public static final ModelLayerLocation PLAYER_EYE_LEFT = register("player", "eye_left");
    public static final ModelLayerLocation PLAYER_PUPIL_RIGHT = register("player", "pupil_right");
    public static final ModelLayerLocation PLAYER_PUPIL_LEFT = register("player", "pupil_left");
    public static final ModelLayerLocation PLAYER_PATTERNS = register("player", "patterns");
    public static final ModelLayerLocation PLAYER_WINGS = register("player", "wings");
    public static final ModelLayerLocation PLAYER_HORN = register("player", "horn");
    public static final ModelLayerLocation PLAYER_CUTIEMARK=  register("player", "cutiemark");

    private static ModelLayerLocation register(final String model) {
        return register(model, "main");
    }

    private static ModelLayerLocation register(final String model, final String layer) {
        ModelLayerLocation result = createLocation(model, layer);
        return result;
    }

    private static ModelLayerLocation createLocation(final String model, final String layer) {
        return new ModelLayerLocation(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, model), layer);
    }
}
