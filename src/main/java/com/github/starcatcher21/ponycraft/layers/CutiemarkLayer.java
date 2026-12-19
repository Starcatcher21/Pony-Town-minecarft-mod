package com.github.starcatcher21.ponycraft.layers;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.SkinManager;
import com.github.starcatcher21.ponycraft.models.CutiemarkModel;
import com.github.starcatcher21.ponycraft.models.PonyModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class CutiemarkLayer extends RenderLayer<AvatarRenderState, PonyModel> {
    private final CutiemarkModel variantModel;

    public CutiemarkLayer(RenderLayerParent<AvatarRenderState, PonyModel> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.variantModel = new CutiemarkModel(CutiemarkModel.createBodyLayer().bakeRoot());
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }

        PonyModel mainModel = this.getParentModel();
        Identifier textureId = Identifier.fromNamespaceAndPath(
            PonyCraft.MOD_ID, "textures/entity/pony/cutiemarkplaceholder.png"
        );
        int tint = 0xFFFFFFFF;

        String uuid = null;
        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }

        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            Identifier playerCutiemarkId = skin.getCutiemarkTextureId();
            if (playerCutiemarkId != null && Minecraft.getInstance().getTextureManager().getTexture(playerCutiemarkId) != null) {
                textureId = playerCutiemarkId;
            }
            RenderType renderType = mainModel.renderType(textureId);
            submitBakedPart(poseStack, submitNodeCollector, mainModel.bodyV0, renderType, lightCoords, 0xFFFFFF);
        }
    }
    private void submitBakedPart(PoseStack poseStack, SubmitNodeCollector collector, ModelPart variantPart,
                                 RenderType renderType, int lightCoords, int tint) {
        poseStack.pushPose();
        collector.submitModelPart(variantPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        poseStack.popPose();
    }
}