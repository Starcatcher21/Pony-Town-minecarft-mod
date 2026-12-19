package com.github.starcatcher21.ponycraft.mixin;

import com.github.starcatcher21.ponycraft.Globals;
import com.github.starcatcher21.ponycraft.models.*;
import net.minecraft.client.model.geom.LayerDefinitions;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

@Mixin(LayerDefinitions.class)
public class LayerDefinitionsMixin {

    @Inject(
            method = "createRoots",
            at = @At("RETURN"),
            cancellable = true
    )
    private static void overridePlayerModelLayers(CallbackInfoReturnable<Map<ModelLayerLocation, LayerDefinition>> cir) {
        // Create a modifiable copy of the returned map
        Map<ModelLayerLocation, LayerDefinition> modifiedMap = new HashMap<>(cir.getReturnValue());

        // Create your custom 128x128 LayerDefinitions
        LayerDefinition pony = LayerDefinition.create(PonyModel.createMesh(CubeDeformation.NONE, 0.0f), Globals.BodyTextureSize, Globals.BodyTextureSize);
        LayerDefinition mane = ManeModel.createBodyLayer();
        LayerDefinition tail = TailModel.createBodyLayer();
        LayerDefinition eye_right = EyeRightModel.createBodyLayer();
        LayerDefinition eye_left = EyeLeftModel.createBodyLayer();
        LayerDefinition pupil_right = PupilRightModel.createBodyLayer();
        LayerDefinition pupil_left = PupilLeftModel.createBodyLayer();
        LayerDefinition patterns = LayerDefinition.create(PonyModel.createMesh(CubeDeformation.NONE, 0.0f), Globals.BodyTextureSize, Globals.BodyTextureSize);
        LayerDefinition wings = WingsModel.createBodyLayer();
        LayerDefinition horn = HornModel.createBodyLayer();
        LayerDefinition cutiemark = CutiemarkModel.createBodyLayer();

        // Overwrite the vanilla player layers
        modifiedMap.put(ModelLayers.PLAYER, pony);
        modifiedMap.put(ModelLayers.PLAYER_SLIM, pony);
        modifiedMap.put(ModModelLayers.PLAYER_MANE, mane);
        modifiedMap.put(ModModelLayers.PLAYER_TAIL, tail);
        modifiedMap.put(ModModelLayers.PLAYER_EYE_RIGHT, eye_right);
        modifiedMap.put(ModModelLayers.PLAYER_EYE_LEFT, eye_left);
        modifiedMap.put(ModModelLayers.PLAYER_PUPIL_RIGHT, pupil_right);
        modifiedMap.put(ModModelLayers.PLAYER_PUPIL_LEFT, pupil_left);
        modifiedMap.put(ModModelLayers.PLAYER_PATTERNS, patterns);
        modifiedMap.put(ModModelLayers.PLAYER_WINGS, wings);
        modifiedMap.put(ModModelLayers.PLAYER_HORN, horn);
        modifiedMap.put(ModModelLayers.PLAYER_CUTIEMARK, cutiemark);

        // Set the modified map as the return value
        cir.setReturnValue(modifiedMap);
    }
}