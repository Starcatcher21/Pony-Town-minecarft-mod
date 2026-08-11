package com.github.starcatcher21.ponytown.layers;

import com.github.starcatcher21.ponytown.*;
import com.github.starcatcher21.ponytown.models.ModModelLayers;
import com.github.starcatcher21.ponytown.models.TailModel;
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

public class TailLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final TailModel<AvatarRenderState> tailModel;

    public TailLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent, EntityRendererProvider.Context context) {
        super(parent);
        this.tailModel = new TailModel<>(context.bakeLayer(ModModelLayers.PLAYER_TAIL));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        int tint = ARGB.color(0xFF, Globals.DefaultPony().TailColor);
        int variant = 0;
        String uuid = null;
        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            tint = ARGB.color(0xFF, skin.TailColor);
            variant = skin.TailVariant;
        }
        RenderType renderType = this.tailModel.renderType(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "textures/entity/pony/tail/" + variant + ".png"));
//        submitNodeCollector.submitModel(this.tailModel, state, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, tint, null, 0x00000000, null);
        submitBakedPart(poseStack, submitNodeCollector, this.tailModel.root(), renderType, lightCoords, tint, state);
    }
    private void submitBakedPart(PoseStack poseStack, SubmitNodeCollector collector, ModelPart variantPart,
                                 RenderType renderType, int lightCoords, int tint, AvatarRenderState state) {
        poseStack.pushPose();
        this.getParentModel().body.translateAndRotate(poseStack);
        poseStack.translate(0.0F, 1.1F, 1.1F);
        this.tailModel.setupAnim(state);
        collector.submitModelPart(variantPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        poseStack.popPose();
    }
}