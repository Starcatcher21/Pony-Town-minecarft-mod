package com.github.starcatcher21.ponycraft.layers;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.models.BodyPatternsModel;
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
        int tintHoof = ARGB.color(0xFF, Globals.DefaultPony().HoofColor);
        String uuid = null;
        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        int pattern = Globals.DefaultPony().BodyPatterns;
        int hoof = Globals.DefaultPony().HoofVariant;

        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            tint = ARGB.color(0xFF, skin.BodyPatternsColors);
            pattern = skin.BodyPatterns;
            tintHoof = ARGB.color(0xFF, skin.HoofColor);
            hoof = skin.HoofVariant;
        }

        RenderType renderType = mainModel.renderType(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/bodypatterns/" + pattern + ".png"));
        RenderType renderTypeHoof = mainModel.renderType(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/hoofs/" + hoof + ".png"));

        submitBakedPart(poseStack, submitNodeCollector, mainModel.head, this.variantModel.headV0, renderType, lightCoords, tint);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.body, this.variantModel.bodyV0, renderType, lightCoords, tint);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.leftArm, this.variantModel.leftArmV0, renderType, lightCoords, tint);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.rightArm, this.variantModel.rightArmV0, renderType, lightCoords, tint);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.leftLeg, this.variantModel.leftLegV0, renderType, lightCoords, tint);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.rightLeg, this.variantModel.rightLegV0, renderType, lightCoords, tint);

        submitBakedPart(poseStack, submitNodeCollector, mainModel.leftArm, this.variantModel.leftArmHoofV0, renderTypeHoof, lightCoords, tintHoof);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.rightArm, this.variantModel.rightArmHoofV0, renderTypeHoof, lightCoords, tintHoof);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.leftLeg, this.variantModel.leftLegHoofV0, renderTypeHoof, lightCoords, tintHoof);
        submitBakedPart(poseStack, submitNodeCollector, mainModel.rightLeg, this.variantModel.rightLegHoofV0, renderTypeHoof, lightCoords, tintHoof);
    }

    private void submitBakedPart(PoseStack poseStack, SubmitNodeCollector collector, ModelPart ponyPart, ModelPart variantPart,
                                 RenderType renderType, int lightCoords, int tint) {
        poseStack.pushPose();
        ponyPart.translateAndRotate(poseStack);
        //? if >=26.3 {
        collector.submitModelPart(variantPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint);
        //?} else {
        /*collector.submitModelPart(variantPart, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);
        *///?}
        poseStack.popPose();
    }
}