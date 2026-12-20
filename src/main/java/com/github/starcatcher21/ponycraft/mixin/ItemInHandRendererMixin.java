package com.github.starcatcher21.ponycraft.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
//? if >=26.3 {
//?} else {
/*import net.minecraft.client.renderer.ItemInHandRenderer;
*///?}
import net.minecraft.client.Minecraft;
//? if >= 26.3 {
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
//? } else {
/*import net.minecraft.client.renderer.ItemInHandRenderer;
*///? }
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >= 26.3 {
@Mixin(FirstPersonHandsAndItemsRenderer.class)
//?} else {
/*@Mixin(ItemInHandRenderer.class)
*///?}
public class ItemInHandRendererMixin {
    @Inject(
            method = "renderPlayerArm",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V",
                    ordinal = 0,
                    shift = At.Shift.AFTER
            ),
            require = 0
    )
    private void offsetPlayerArm(
            //? if >= 26.3 {
            final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final float inverseArmHeight, final float attackValue, final HumanoidArm arm, final PlayerRenderState playerState, CallbackInfo ci
            //? } else {
            /*PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords,
            float inverseArmHeight, float attackValue, HumanoidArm arm, CallbackInfo ci
            *///? }
    ) {
        boolean isRightArm = arm != HumanoidArm.LEFT;
        float xOffset = isRightArm ? 1f : -1f;
        float yOffset = -0.6f;
        poseStack.translate(xOffset, yOffset, 0.0f);
    }
}