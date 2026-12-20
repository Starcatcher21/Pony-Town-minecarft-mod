package com.github.starcatcher21.ponycraft.mixin;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.models.BodyPatternsModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {

    @Unique
    private BodyPatternsModel ponytown$bodyPatternsModel;

    @Inject(at = @At("HEAD"), method = "renderHand", cancellable = true)
    private void renderHand(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, Identifier skinTexture, ModelPart arm, boolean hasSleeve, CallbackInfo ci) {
        AvatarRenderer renderer = (AvatarRenderer) (Object) this;
        PlayerModel model = (PlayerModel) renderer.getModel();

        if (this.ponytown$bodyPatternsModel == null) {
            this.ponytown$bodyPatternsModel = new BodyPatternsModel(BodyPatternsModel.createBodyLayer().bakeRoot());
        }

        arm.resetPose();
        arm.visible = true;

        model.leftSleeve.visible = hasSleeve;
        model.rightSleeve.visible = hasSleeve;
        model.leftArm.zRot = -0.1f;
        model.rightArm.zRot = 0.1f;

        String uuid = Minecraft.getInstance().player != null ? Minecraft.getInstance().player.getStringUUID() : null;

        int bodyTint = ARGB.color(0xFF, Globals.DefaultPony().BodyColor);
        int patternTint = ARGB.color(0xFF, Globals.DefaultPony().BodyPatternsColors);
        int hoofTint = ARGB.color(0xFF, Globals.DefaultPony().HoofColor);

        int pattern = Globals.DefaultPony().BodyPatterns;
        int hoof = Globals.DefaultPony().HoofVariant;

        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            if (skin != null) {
                bodyTint = ARGB.color(0xFF, skin.BodyColor);
                patternTint = ARGB.color(0xFF, skin.BodyPatternsColors);
                hoofTint = ARGB.color(0xFF, skin.HoofColor);
                pattern = skin.BodyPatterns;
                hoof = skin.HoofVariant;
            }
        }

        //? if >=26.3 {
        submitNodeCollector.submitModelPart(arm, poseStack, RenderTypes.entityTranslucent(skinTexture), lightCoords, OverlayTexture.NO_OVERLAY, null, bodyTint);
        //?} else {
        /*submitNodeCollector.submitModelPart(arm, poseStack, RenderTypes.entityTranslucent(skinTexture), lightCoords, OverlayTexture.NO_OVERLAY, null, bodyTint, null);
        *///?}

        boolean isRightArm = (arm == model.rightArm);
        ModelPart patternArmPart = isRightArm ? this.ponytown$bodyPatternsModel.rightArmV0 : this.ponytown$bodyPatternsModel.leftArmV0;
        ModelPart hoofArmPart = isRightArm ? this.ponytown$bodyPatternsModel.rightArmHoofV0 : this.ponytown$bodyPatternsModel.leftArmHoofV0;

        RenderType patternRenderType = model.renderType(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/bodypatterns/" + pattern + ".png"));
        RenderType hoofRenderType = model.renderType(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "textures/entity/pony/hoofs/" + hoof + ".png"));

        ponytown$submitBakedPart(poseStack, submitNodeCollector, arm, patternArmPart, patternRenderType, lightCoords, patternTint);
        ponytown$submitBakedPart(poseStack, submitNodeCollector, arm, hoofArmPart, hoofRenderType, lightCoords, hoofTint);

        ci.cancel();
    }

    @Unique
    private void ponytown$submitBakedPart(PoseStack poseStack, SubmitNodeCollector collector, ModelPart ponyPart, ModelPart variantPart,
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

    @Inject(
            method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL")
    )
    private void extractPlayerUuid(Avatar entity, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (state instanceof CustomRenderState customState) {
            customState.ponytown$setUuid(entity.getUUID().toString());
            customState.ponytown$setOnGround(entity.onGround());
            customState.ponytown$setAirTIme(entity.onGround() ? 0 : (int) Math.floor(entity.fallDistance));
            customState.ponytown$setCreative(entity.isInvulnerable());
        }
    }

    @Redirect(
            method = "setupRotations(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;FF)V",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;shouldApplyFlyingYRot:Z"
            )
    )
    private boolean disableFlyingYRot(AvatarRenderState state) {
        return false;
    }

    @Redirect(
            method = "setupRotations(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;FF)V",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;isAutoSpinAttack:Z"
            )
    )
    private boolean disableFlyingYRot2(AvatarRenderState state) {
        return true;
    }
}