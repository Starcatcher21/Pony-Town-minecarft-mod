package com.github.starcatcher21.ponycraft.layers;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.models.HornModel;
import com.github.starcatcher21.ponycraft.models.ModModelLayers;
import com.github.starcatcher21.ponycraft.models.PonyModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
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
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }
        int tint = ARGB.color(0xFF, Globals.DefaultPony().HornColor);
        int tint2 = ARGB.color(0xFF, Globals.DefaultPony().HornColor2);
        int variant = Globals.DefaultPony().HornVariant;
        String uuid = null;

        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            tint = ARGB.color(0xFF, skin.HornColor);
            tint2 = ARGB.color(0xFF, skin.HornColor2);
            variant = skin.HornVariant;
        }

        RenderType renderType = this.hornModel.renderType(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/horn/" + variant + ".png"));

        ModelPart hatPart = this.hornModel.root().getChild("hat");
        ModelPart targetVariantPart = hatPart.getChild("variant_" + variant);

        if (!PonySkin.isHornHaveSecondColor(variant)) {
            submitBakedPart(poseStack, submitNodeCollector, targetVariantPart, renderType, lightCoords, tint);
        } else {
            submitBakedPart(poseStack, submitNodeCollector, targetVariantPart, renderType, lightCoords, tint);

            // Render color_1 children
            for (int i = 0; i < 20; i++) {
                String childName = "color_1_" + i;
                if (targetVariantPart.hasChild(childName)) {
                    submitBakedPart(poseStack, submitNodeCollector, targetVariantPart.getChild(childName), renderType, lightCoords, tint);
                }
            }

            // Render color_2 children with skin.ManeColor2 (tint2)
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
        collector.submitModelPart(modelPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        poseStack.popPose();
    }
}