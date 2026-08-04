package com.github.starcatcher21.ponytown.mixin;

import com.github.starcatcher21.ponytown.CustomRenderState;
import com.github.starcatcher21.ponytown.Globals;
import com.github.starcatcher21.ponytown.PonySkin;
import com.github.starcatcher21.ponytown.SkinManager;
import com.mojang.authlib.minecraft.client.MinecraftClient;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(at = @At("HEAD"), method = "renderHand", cancellable = true)
    private void renderHand(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, Identifier skinTexture, ModelPart arm, boolean hasSleeve, CallbackInfo ci) {
        AvatarRenderer renderer = (AvatarRenderer) (Object) this;
        PlayerModel model = (PlayerModel) renderer.getModel();

        // 1. Reset base pose
        arm.resetPose();
        arm.visible = true;

        model.leftSleeve.visible = hasSleeve;
        model.rightSleeve.visible = hasSleeve;
        model.leftArm.zRot = -0.1f;
        model.rightArm.zRot = 0.1f;

        // 3. Obtain color tint
        String uuid = Minecraft.getInstance().player.getStringUUID();
        int tint = ARGB.color(0xFF, Globals.DefaultPony().BodyColor);
        if (uuid != null) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            if (skin != null) {
                tint = ARGB.color(0xFF, skin.BodyColor);
            }
        }

        submitNodeCollector.submitModelPart(arm, poseStack, RenderTypes.entityTranslucent(skinTexture), lightCoords, OverlayTexture.NO_OVERLAY, null, tint, null);

        ci.cancel();
    }
    @Inject(
            method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL")
    )
    private void extractPlayerUuid(Avatar entity, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (state instanceof CustomRenderState customState) {
            customState.ponytown$setUuid(entity.getUUID().toString());
        }
    }
}