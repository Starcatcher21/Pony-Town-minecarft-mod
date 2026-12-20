package com.github.starcatcher21.ponycraft.layers;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.models.ManeModel;
import com.github.starcatcher21.ponycraft.models.ModModelLayers;
import com.github.starcatcher21.ponycraft.models.PonyModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class ManeLayer extends RenderLayer<AvatarRenderState, PonyModel> {
    private final ManeModel<AvatarRenderState> maneModel;

    public ManeLayer(RenderLayerParent<AvatarRenderState, PonyModel> parent, EntityRendererProvider.Context context) {
        super(parent);
        this.maneModel = new ManeModel<>(context.bakeLayer(ModModelLayers.PLAYER_MANE));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords,
                       AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }

        int tint     = ARGB.color(0xFF, Globals.DefaultPony().ManeColor);
        int tint2    = ARGB.color(0xFF, Globals.DefaultPony().ManeColor2);
        int tintBack = ARGB.color(0xFF, Globals.DefaultPony().BackManeColor);
        int variant     = Globals.DefaultPony().ManeVariant;
        int backVariant = Globals.DefaultPony().BackManeVariant;
        String uuid = null;

        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            if (skin != null) {
                tint     = ARGB.color(0xFF, skin.ManeColor);
                tint2    = ARGB.color(0xFF, skin.ManeColor2);
                tintBack = ARGB.color(0xFF, skin.BackManeColor);
                variant     = skin.ManeVariant;
                backVariant = skin.BackManeVariant;
            }
        }

        // Clamp corrupt values (e.g. 0xFFFFFF written by an old/buggy payload or preset)
        if (variant < 0 || variant >= Globals.MANE_VARIANT) variant = 0;
        if (backVariant < 0 || backVariant >= Globals.BACK_MANE_VARIANT) backVariant = 0;

        RenderType renderType = this.maneModel.renderType(
                Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/mane/" + variant + ".png"));
        RenderType backRenderType = this.maneModel.renderType(
                Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/mane_back/" + backVariant + ".png"));

        ModelPart hatPart = this.maneModel.root().getChild("hat");

        String variantKey = "variant_" + variant;
        if (!hatPart.hasChild(variantKey)) {
            PonyCraft.LOGGER.warn("[mane] missing part '{}' — falling back to variant_0 (skin corrupted?)", variantKey);
            variantKey = "variant_0";
        }
        ModelPart targetVariantPart = hatPart.getChild(variantKey);

        String backVariantKey = "back_variant_" + backVariant;
        if (!hatPart.hasChild(backVariantKey)) {
            PonyCraft.LOGGER.warn("[mane] missing part '{}' — falling back to back_variant_0 (skin corrupted?)", backVariantKey);
            backVariantKey = "back_variant_0";
        }
        ModelPart targetBackVariantPart = hatPart.getChild(backVariantKey);

        if (!PonySkin.isManeHaveSecondColor(variant)) {
            submitBakedPart(poseStack, submitNodeCollector, targetVariantPart, renderType, lightCoords, tint);
        } else {
            submitBakedPart(poseStack, submitNodeCollector, targetVariantPart, renderType, lightCoords, tint);

            for (int i = 0; i < 20; i++) {
                String childName = "color_1_" + i;
                if (targetVariantPart.hasChild(childName)) {
                    submitBakedPart(poseStack, submitNodeCollector, targetVariantPart.getChild(childName), renderType, lightCoords, tint);
                }
            }
            for (int i = 0; i < 20; i++) {
                String childName = "color_2_" + i;
                if (targetVariantPart.hasChild(childName)) {
                    submitBakedPart(poseStack, submitNodeCollector, targetVariantPart.getChild(childName), renderType, lightCoords, tint2);
                }
            }
        }
        submitBakedPart(poseStack, submitNodeCollector, targetBackVariantPart, backRenderType, lightCoords, tintBack);
    }

    private void submitBakedPart(PoseStack poseStack, SubmitNodeCollector collector, ModelPart modelPart,
                                 RenderType renderType, int lightCoords, int tint) {
        poseStack.pushPose();
        this.getParentModel().head.translateAndRotate(poseStack);
        //? if >=26.3 {
        collector.submitModelPart(modelPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint);
        //?} else {
        /*collector.submitModelPart(modelPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        *///?}
        poseStack.popPose();
    }
}