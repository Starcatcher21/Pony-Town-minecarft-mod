package com.github.starcatcher21.ponycraft.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {

    @Shadow
    private @Nullable Entity entity;

    @Shadow
    public abstract Vec3 position();

    @Shadow
    protected abstract void setPosition(Vec3 position);

    @Inject(method = "update", at = @At("TAIL"))
    private void offsetCameraOnElytra(DeltaTracker deltaTracker, CallbackInfo ci) {
        // Ensure entity is a living entity and is currently gliding with an elytra
        if (this.entity instanceof LivingEntity living && living.isFallFlying()) {

            // Adjust this offset value (e.g., 0.8 blocks up)
            double yOffset = 0.8;

            // Shift the camera position vertically upwards
            Vec3 currentPos = this.position();
            this.setPosition(currentPos.add(0.0, yOffset, 0.0));
        }
    }
}