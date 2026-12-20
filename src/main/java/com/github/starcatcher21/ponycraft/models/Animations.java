package com.github.starcatcher21.ponycraft.models;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Ease;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public class Animations {
    public static void thirdPersonAttackHand(final PonyModel model, final AvatarRenderState state) {
        //? if >=26.3 {
        float attackTime = state.swingAnimation;
        HumanoidArm arm = state.currentSwing != null
                ? (state.currentSwing.hand() == InteractionHand.MAIN_HAND ? state.mainArm : state.mainArm.getOpposite())
                : state.mainArm;
        //?} else {
        /*float attackTime = state.attackTime;
        HumanoidArm arm = state.attackArm;
        *///?}
        ModelPart var10000 = model.rightArm;
        var10000.yRot -= model.body.yRot;
        var10000 = model.leftArm;
        var10000.yRot -= model.body.yRot;
        var10000 = model.leftArm;
        var10000.xRot -= model.body.yRot;
        float prepare = Ease.inOutSine(progress(attackTime, 0.0F, 0.05F));
        float attack = Ease.inQuad(progress(attackTime, 0.05F, 0.2F));
        float retract = Ease.inOutExpo(progress(attackTime, 0.4F, 1.0F));
        var10000 = model.getArm(arm);
        var10000.xRot += (90.0F * prepare - 120.0F * attack + 30.0F * retract) * ((float)Math.PI / 180F);
    }

    private static float progress(final float time, final float start, final float end) {
        return Mth.clamp(Mth.inverseLerp(time, start, end), 0.0F, 1.0F);
    }

    public static final AnimationDefinition atack_right = AnimationDefinition.Builder.withLength(0.5F)
            .addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.125F, KeyframeAnimations.degreeVec(-40.8975F, 12.5084F, 12.6583F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-41.795F, 25.0169F, 25.3166F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.375F, KeyframeAnimations.degreeVec(-17.3578F, 18.8964F, 22.2478F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
            ))
            .build();

    public static final AnimationDefinition atack_left = AnimationDefinition.Builder.withLength(0.5F)
            .addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.125F, KeyframeAnimations.degreeVec(40.8975F, 12.5084F, 12.6583F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(41.795F, 25.0169F, 25.3166F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.375F, KeyframeAnimations.degreeVec(17.3578F, 18.8964F, 22.2478F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
            ))
            .build();
}