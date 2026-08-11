package com.github.starcatcher21.ponytown.layers;

import com.github.starcatcher21.ponytown.*;
import com.github.starcatcher21.ponytown.models.*;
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

public class EyesLayer extends RenderLayer<AvatarRenderState, PonyModel> {
    private final EyeRightModel<AvatarRenderState> eyeRightModel;
    private final EyeLeftModel<AvatarRenderState> eyeLeftModel;
    private final PupilRightModel<AvatarRenderState> pupilRightModel;
    private final PupilLeftModel<AvatarRenderState> pupilLeftModel;

    public EyesLayer(RenderLayerParent<AvatarRenderState, PonyModel> parent, EntityRendererProvider.Context context) {
        super(parent);
        this.eyeRightModel = new EyeRightModel<>(context.bakeLayer(ModModelLayers.PLAYER_EYE_RIGHT));
        this.eyeLeftModel = new EyeLeftModel<>(context.bakeLayer(ModModelLayers.PLAYER_EYE_LEFT));
        this.pupilRightModel = new PupilRightModel<>(context.bakeLayer(ModModelLayers.PLAYER_PUPIL_RIGHT));
        this.pupilLeftModel = new PupilLeftModel<>(context.bakeLayer(ModModelLayers.PLAYER_PUPIL_LEFT));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        int tint = ARGB.color(0xFF, Globals.DefaultPony().EyeColor);
        int tintPupil = ARGB.color(0xFF, Globals.DefaultPony().PupilColor);
        int eyevariant = Globals.DefaultPony().EyeVariant;
        int pupilvariant = Globals.DefaultPony().PupilVariant;
        String uuid = null;
        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            tint = ARGB.color(0xFF, skin.EyeColor);
            tintPupil = ARGB.color(0xFF, skin.PupilColor);
            eyevariant = skin.EyeVariant;
            pupilvariant = skin.PupilVariant;
        }
        RenderType renderTypeRight = this.eyeRightModel.renderType(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "textures/entity/pony/eye/" + eyevariant + ".png"));
        RenderType renderTypeLeft = this.eyeRightModel.renderType(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "textures/entity/pony/eye/" + eyevariant + ".png"));
        RenderType pupilTypeRight = this.pupilRightModel.renderType(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "textures/entity/pony/pupil/"+ pupilvariant + ".png"));
        RenderType pupilTypeLeft = this.pupilLeftModel.renderType(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "textures/entity/pony/pupil/"+ pupilvariant + ".png"));
//        submitNodeCollector.submitModel(this.eyeRightModel, state, poseStack, renderTypeRight, lightCoords, OverlayTexture.NO_OVERLAY, tint, null, 0x00000000, null);
//        submitNodeCollector.submitModel(this.eyeLeftModel, state, poseStack, renderTypeLeft, lightCoords, OverlayTexture.NO_OVERLAY, tint, null, 0x00000000, null);
//        submitNodeCollector.submitModel(this.pupilRightModel, state, poseStack, pupilTypeRight, lightCoords, OverlayTexture.NO_OVERLAY, tintPupil, null, 0x00000000, null);
//        submitNodeCollector.submitModel(this.pupilLeftModel, state, poseStack, pupilTypeLeft, lightCoords, OverlayTexture.NO_OVERLAY, tintPupil, null, 0x00000000, null);
        submitBakedPart(poseStack, submitNodeCollector, this.eyeRightModel.root(), renderTypeRight, lightCoords, tint,state);
        submitBakedPart(poseStack, submitNodeCollector, this.eyeLeftModel.root(), renderTypeLeft, lightCoords, tint, state);
        submitBakedPart(poseStack, submitNodeCollector, this.pupilLeftModel.root(), pupilTypeLeft, lightCoords, tintPupil, state);
        submitBakedPart(poseStack, submitNodeCollector, this.pupilRightModel.root(), pupilTypeRight, lightCoords, tintPupil,state);
    }

    private void submitBakedPart(PoseStack poseStack, SubmitNodeCollector collector, ModelPart variantPart,
                                 RenderType renderType, int lightCoords, int tint, AvatarRenderState state) {
        poseStack.pushPose();
        this.getParentModel().head.translateAndRotate(poseStack);
        this.pupilRightModel.setupAnim(state);
        this.pupilLeftModel.setupAnim(state);
        this.eyeLeftModel.setupAnim(state);
        this.eyeRightModel.setupAnim(state);
        collector.submitModelPart(variantPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        poseStack.popPose();
    }
}