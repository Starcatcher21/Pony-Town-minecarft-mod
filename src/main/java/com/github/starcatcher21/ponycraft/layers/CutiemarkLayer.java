package com.github.starcatcher21.ponycraft.layers;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.models.CutiemarkModel;
import com.github.starcatcher21.ponycraft.models.ModModelLayers;
import com.github.starcatcher21.ponycraft.models.PonyModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class CutiemarkLayer extends RenderLayer<AvatarRenderState, PonyModel> {
    private final CutiemarkModel cutiemarkModel;

    public CutiemarkLayer(RenderLayerParent<AvatarRenderState, PonyModel> parent, EntityRendererProvider.Context context) {
        super(parent);
        this.cutiemarkModel = new CutiemarkModel(context.bakeLayer(ModModelLayers.PLAYER_CUTIEMARK));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords,
                       AvatarRenderState state, float yRot, float xRot) {
        if (!(state instanceof CustomRenderState custom)) {
            return;
        }
        String uuid = custom.ponytown$getUuid();
        if (uuid == null) return;

        PonySkin skin = SkinManager.CACHE.get(uuid);
        if (skin == null) return;

        byte[] bytes = skin.getCutiemarkBytes();
        if (bytes == null || bytes.length == 0) return;

        Identifier texture = CutiemarkTextureCache.getOrCreate(uuid, bytes);
        if (texture == null) {
            PonyCraft.LOGGER.warn("Cutiemark texture creation failed for {}", uuid);
            return;
        }

        PonyModel parentModel = this.getParentModel();

        poseStack.pushPose();

        parentModel.body.translateAndRotate(poseStack);

        poseStack.scale(0.375f, 0.375f, 0.375f);

        this.cutiemarkModel.setupAnim(state);

        // Option A: only the right flank renders
        this.cutiemarkModel.cutiemarkRight.visible = true;
        this.cutiemarkModel.cutiemarkLeft.visible = true;

        //? if >=26.3 {
        collector.submitModel(
                this.cutiemarkModel,
                state,
                poseStack,
                texture,
                lightCoords,
                OverlayTexture.NO_OVERLAY,
                0x0
        );
        //?} else {
        /*collector.submitModel(
                this.cutiemarkModel,
                state,
                poseStack,
                texture,
                lightCoords,
                OverlayTexture.NO_OVERLAY,
                0x0,
                null
        );
        *///?}

        poseStack.popPose();
    }
}