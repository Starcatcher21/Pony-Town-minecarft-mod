package com.github.starcatcher21.ponycraft.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class ItemInHandRendererMixin {
    @Inject(
            method = "renderPlayerArm",
            at = @At(
                    value = "INVOKE",
                    // Targets the first translate call in renderPlayerArm
                    target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V",
                    ordinal = 0,
                    shift = At.Shift.AFTER
            )
    )
    private void offsetPlayerArm(
            PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, float inverseArmHeight, float attackValue, HumanoidArm arm, CallbackInfo ci
    ) {
        boolean isRightArm = arm != HumanoidArm.LEFT;

        // Smaller, subtler values work much better inside local hand space:
        float xOffset = isRightArm ? 1f : -1f; // Positive moves right (outward)
        float yOffset = -0.6f;                       // Negative moves down

        poseStack.translate(xOffset, yOffset, 0.0f);
    }
}
