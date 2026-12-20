package com.github.starcatcher21.ponycraft.layers;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.models.HornModel;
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

public class HornLayer extends RenderLayer<AvatarRenderState, PonyModel> {
    private final HornModel<AvatarRenderState> hornModel;

    public HornLayer(RenderLayerParent<AvatarRenderState, PonyModel> parent, EntityRendererProvider.Context context) {
        super(parent);
        this.hornModel = new HornModel<>(context.bakeLayer(ModModelLayers.PLAYER_HORN));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords,
                       AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }

        int tint  = ARGB.color(0xFF, Globals.DefaultPony().HornColor);
        int tint2 = ARGB.color(0xFF, Globals.DefaultPony().HornColor2);
        int variant = Globals.DefaultPony().HornVariant;
        String uuid = null;

        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            if (skin != null) {
                tint  = ARGB.color(0xFF, skin.HornColor);
                tint2 = ARGB.color(0xFF, skin.HornColor2);
                variant = skin.HornVariant;
            }
        }

        if (variant < 0 || variant >= Globals.HORN_VARIANTS) variant = 0;

        RenderType renderType = this.hornModel.renderType(
                Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/horn/" + variant + ".png"));

        ModelPart hatPart = this.hornModel.root().getChild("hat");
        String variantKey = "variant_" + variant;
        if (!hatPart.hasChild(variantKey)) {
            PonyCraft.LOGGER.warn("[horn] missing part '{}' — falling back to variant_0 (skin corrupted?)", variantKey);
            variantKey = "variant_0";
        }
        ModelPart targetVariantPart = hatPart.getChild(variantKey);

        if (!PonySkin.isHornHaveSecondColor(variant)) {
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