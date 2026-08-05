package com.github.starcatcher21.ponytown.layers;

import com.github.starcatcher21.ponytown.*;
import com.github.starcatcher21.ponytown.models.BodyPatternsModel;
import com.github.starcatcher21.ponytown.models.PonyModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class BodyPatternsLayer extends RenderLayer<AvatarRenderState, PonyModel> {
    private final BodyPatternsModel variantModel;

    public BodyPatternsLayer(RenderLayerParent<AvatarRenderState, PonyModel> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.variantModel = new BodyPatternsModel(BodyPatternsModel.createBodyLayer().bakeRoot());
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }

        PonyModel mainModel = this.getParentModel();

        int tint = ARGB.color(0xFF, Globals.DefaultPony().BodyPatternsColors);
        String uuid = null;
        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        int pattern = Globals.DefaultPony().BodyPatterns;

        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            tint = ARGB.color(0xFF, skin.BodyPatternsColors);
            pattern = skin.BodyPatterns;
        }

        RenderType renderType = mainModel.renderType(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "textures/entity/pony/bodypatterns/" + pattern + ".png"));

        variantModel.syncWithPonyModel(mainModel, state);

        poseStack.pushPose();
        poseStack.translate(this.variantModel.headV0.x / 16.0F, this.variantModel.headV0.y / 16.0F, this.variantModel.headV0.z / 16.0F);
        poseStack.mulPose(com.mojang.math.Axis.YP.rotation(state.yRot * ((float)Math.PI / 180F)));
        poseStack.mulPose(com.mojang.math.Axis.XP.rotation(state.xRot * ((float)Math.PI / 180F)));
        poseStack.translate(-this.variantModel.headV0.x / 16.0F, -this.variantModel.headV0.y / 16.0F, -this.variantModel.headV0.z / 16.0F);
        submitNodeCollector.submitModelPart(this.variantModel.headV0, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        poseStack.popPose();

        submitNodeCollector.submitModelPart(this.variantModel.bodyV0, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        submitNodeCollector.submitModelPart(this.variantModel.leftArmV0, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        submitNodeCollector.submitModelPart(this.variantModel.rightArmV0, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        submitNodeCollector.submitModelPart(this.variantModel.leftLegV0, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        submitNodeCollector.submitModelPart(this.variantModel.rightLegV0, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
    }
}