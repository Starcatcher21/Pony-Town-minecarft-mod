package com.github.starcatcher21.ponycraft.models;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
//? if fabric {
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
//? }
import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.effects.SpearAnimations;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Ease;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

//? if >=26.3 {
import net.minecraft.world.item.SwingAnimationType;
//?} else {
/*import net.minecraft.world.item.SwingAnimationType;
*///?}

import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public class PonyModel extends PlayerModel {
    protected static final Map<EquipmentSlot, Set<String>> ADULT_ARMOR_PARTS_PER_SLOT;
    protected static final Map<EquipmentSlot, Set<String>> BABY_ARMOR_PARTS_PER_SLOT;

    public final ModelPart head;
    public final ModelPart hat;
    public final ModelPart body;
    public final ModelPart rightArm;
    public final ModelPart leftArm;
    public final ModelPart rightLeg;
    public final ModelPart leftLeg;

    public final ModelPart bodyV0;
    public final ModelPart rightArmV0;
    public final ModelPart leftArmV0;
    public final ModelPart rightLegV0;
    public final ModelPart leftLegV0;

    public PonyModel(final ModelPart root, final Function<Identifier, RenderType> renderType) {
        super(root, false);
        this.head = root.getChild("head");
        this.hat = this.head.getChild("hat");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.bodyV0 = this.body.getChild("variant0");
        this.rightArmV0 = this.rightArm.getChild("variant0");
        this.leftArmV0 = this.leftArm.getChild("variant0");
        this.rightLegV0 = this.rightLeg.getChild("variant0");
        this.leftLegV0 = this.leftLeg.getChild("variant0");
    }

    //? if >=26.3 {
    private static HumanoidArm getAttackArm(HumanoidRenderState state) {
        if (state.currentSwing == null) return state.mainArm;
        return state.currentSwing.hand() == InteractionHand.MAIN_HAND ? state.mainArm : state.mainArm.getOpposite();
    }

    private static float getAttackTime(HumanoidRenderState state) {
        return state.swingAnimation;
    }

    private static net.minecraft.world.item.SwingAnimationType getSwingType(HumanoidRenderState state) {
        if (state.currentSwing == null || state.currentSwing.animation() == null) return net.minecraft.world.item.SwingAnimationType.NONE;
        return state.currentSwing.animation().type();
    }
    //?} else {
    /*private static HumanoidArm getAttackArm(HumanoidRenderState state) {
        return state.attackArm;
    }

    private static float getAttackTime(HumanoidRenderState state) {
        return state.attackTime;
    }

    private static SwingAnimationType getSwingType(HumanoidRenderState state) {
        return state.swingAnimationType;
    }
    *///?}

    public static MeshDefinition createMesh(final CubeDeformation g, final float yOffset) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 25).addBox(-2.99F, -13.5F, -3.996F, 6.0F, 5.0F, 7.0F, g)
                .texOffs(16, 41).addBox(-2.04F, -8.5F, -0.996F, 4.0F, 9.0F, 4.0F, g)
                .texOffs(50, 0).addBox(-2.54F, -16.5F, 1.994F, 2.0F, 3.0F, 1.0F, g)
                .texOffs(16, 37).addBox(0.56F, -16.5F, 1.994F, 2.0F, 3.0F, 1.0F, g)
                .texOffs(48, 45).addBox(-1.99F, -11.5F, -6.996F, 4.0F, 3.0F, 3.0F, g), PartPose.offset(-0.01F, 8.5F, -10.004F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -10.0F, 8.0F, 8.0F, 17.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 9.0F, -1.0F));

        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(26, 25).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, g), PartPose.offset(3.0F, 13.5F, -8.0F));

        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 37).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, g), PartPose.offset(-3.0F, 13.5F, -8.0F));

        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(32, 41).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, g)
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, g), PartPose.offset(3.0F, 13.0F, 7.0F));

        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(42, 25).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, g)
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, g), PartPose.offset(-3.0F, 13.0F, 7.0F));

        head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), PartPose.ZERO);
        left_arm.addOrReplaceChild("left_sleeve", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), PartPose.ZERO);
        right_arm.addOrReplaceChild("right_sleeve", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), PartPose.ZERO);
        left_leg.addOrReplaceChild("left_pants", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), PartPose.ZERO);
        right_leg.addOrReplaceChild("right_pants", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), PartPose.ZERO);
        body.addOrReplaceChild("jacket", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), PartPose.ZERO);

        body.addOrReplaceChild("variant0", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-4.0F, -4.0F, -10.0F, 8.0F, 8.0F, 17.0F, new CubeDeformation(0.06F)), PartPose.ZERO);

        left_arm.addOrReplaceChild("variant0", CubeListBuilder.create().texOffs(26, 25)
                .addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        right_arm.addOrReplaceChild("variant0", CubeListBuilder.create().texOffs(0, 37)
                .addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        left_leg.addOrReplaceChild("variant0", CubeListBuilder.create().texOffs(32, 41)
                .addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        right_leg.addOrReplaceChild("variant0", CubeListBuilder.create().texOffs(42, 25)
                .addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        return mesh;
    }

    @Override
    public void translateToHand(final HumanoidRenderState state, final HumanoidArm arm, final PoseStack poseStack) {
        this.root.translateAndRotate(poseStack);
        this.getArm(arm).translateAndRotate(poseStack);
    }

    public ModelPart getArm(final HumanoidArm arm) {
        return arm == HumanoidArm.LEFT ? this.leftArm : this.rightArm;
    }

    @Override
    public ModelPart getHead() {
        return this.head;
    }

    @Override
    public void translateToHead(PoseStack poseStack) {
        poseStack.translate(0, -0.5, 0);
        this.getHead().translateAndRotate(poseStack);
    }

    static {
        ADULT_ARMOR_PARTS_PER_SLOT = Maps.newEnumMap(Map.of(
                EquipmentSlot.HEAD, Set.of("head"),
                EquipmentSlot.CHEST, Set.of("body", "left_arm", "right_arm"),
                EquipmentSlot.LEGS, Set.of("left_leg", "right_leg", "body"),
                EquipmentSlot.FEET, Set.of("left_leg", "right_leg")
        ));
        BABY_ARMOR_PARTS_PER_SLOT = Maps.newEnumMap(Map.of(
                EquipmentSlot.HEAD, Set.of("head"),
                EquipmentSlot.CHEST, Set.of("body", "left_arm", "right_arm"),
                EquipmentSlot.LEGS, Set.of("left_leg", "right_leg", "waist"),
                EquipmentSlot.FEET, Set.of("left_foot", "right_foot")
        ));
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        boolean rightHanded;
        super.setupAnim(state);

        this.bodyV0.visible = false;
        this.rightArmV0.visible = false;
        this.leftArmV0.visible = false;
        this.rightLegV0.visible = false;
        this.leftLegV0.visible = false;

        HumanoidModel.ArmPose leftArmPose = ((HumanoidRenderState) state).leftArmPose;
        HumanoidModel.ArmPose rightArmPose = ((HumanoidRenderState) state).rightArmPose;
        float swimAmount = ((HumanoidRenderState) state).swimAmount;
        boolean fallFlying = ((HumanoidRenderState) state).isFallFlying;
        this.head.xRot = ((HumanoidRenderState) state).xRot * ((float) Math.PI / 180);
        this.head.yRot = ((HumanoidRenderState) state).yRot * ((float) Math.PI / 180);
        if (swimAmount > 0.0f) {
            this.head.xRot = Mth.rotLerpRad(swimAmount, this.head.xRot, -0.7853982f);
        }
        float animationPos = ((HumanoidRenderState) state).walkAnimationPos;
        float animationSpeed = ((HumanoidRenderState) state).walkAnimationSpeed;
        this.rightArm.xRot = Mth.cos(animationPos * 0.6662f + (float) Math.PI) * 2.0f * animationSpeed * 0.5f / ((HumanoidRenderState) state).speedValue;
        this.leftArm.xRot = Mth.cos(animationPos * 0.6662f) * 2.0f * animationSpeed * 0.5f / ((HumanoidRenderState) state).speedValue;
        this.rightLeg.xRot = Mth.cos(animationPos * 0.6662f) * 1.4f * animationSpeed / ((HumanoidRenderState) state).speedValue;
        this.leftLeg.xRot = Mth.cos(animationPos * 0.6662f + (float) Math.PI) * 1.4f * animationSpeed / ((HumanoidRenderState) state).speedValue;
        this.rightLeg.yRot = 0.005f;
        this.leftLeg.yRot = -0.005f;
        this.rightLeg.zRot = 0.005f;
        this.leftLeg.zRot = -0.005f;
        if (((HumanoidRenderState) state).isPassenger) {
            this.rightArm.xRot += -0.62831855f;
            this.leftArm.xRot += -0.62831855f;
            this.rightLeg.xRot = -1.4137167f;
            this.rightLeg.yRot = 0.31415927f;
            this.rightLeg.zRot = 0.07853982f;
            this.leftLeg.xRot = -1.4137167f;
            this.leftLeg.yRot = -0.31415927f;
            this.leftLeg.zRot = -0.07853982f;
        }
        boolean bl = rightHanded = ((HumanoidRenderState) state).mainArm == HumanoidArm.RIGHT;
        if (((HumanoidRenderState) state).isUsingItem) {
            boolean mainHandUsed;
            boolean bl2 = mainHandUsed = ((HumanoidRenderState) state).useItemHand == InteractionHand.MAIN_HAND;
            if (mainHandUsed == rightHanded) {
                this.poseRightArm(state);
                if (!((HumanoidRenderState) state).rightArmPose.affectsOffhandPose()) {
                    this.poseLeftArm(state);
                }
            } else {
                this.poseLeftArm(state);
                if (!((HumanoidRenderState) state).leftArmPose.affectsOffhandPose()) {
                    this.poseRightArm(state);
                }
            }
        } else {
            boolean twoHandedOffhand;
            boolean bl3 = twoHandedOffhand = rightHanded ? leftArmPose.isTwoHanded() : rightArmPose.isTwoHanded();
            if (rightHanded != twoHandedOffhand) {
                this.poseLeftArm(state);
                if (!((HumanoidRenderState) state).leftArmPose.affectsOffhandPose()) {
                    this.poseRightArm(state);
                }
            } else {
                this.poseRightArm(state);
                if (!((HumanoidRenderState) state).rightArmPose.affectsOffhandPose()) {
                    this.poseLeftArm(state);
                }
            }
        }
        this.setupAttackAnimation(state);
        if (((HumanoidRenderState) state).isCrouching) {
            this.body.xRot = 0.3f;
            this.rightArm.xRot += 0.4f;
            this.leftArm.xRot += 0.4f;
            this.head.y -= -1f;
        }
        if (swimAmount > 0.0f) {
            float leftArmSwimAmount;
            float swimPos = animationPos % 26.0f;
            HumanoidArm attackArm = getAttackArm((HumanoidRenderState) state);
            float rightArmSwimAmount = ((HumanoidRenderState) state).rightArmPose == HumanoidModel.ArmPose.SPEAR || attackArm == HumanoidArm.RIGHT && getAttackTime((HumanoidRenderState) state) > 0.0f ? 0.0f : swimAmount;
            float f = leftArmSwimAmount = ((HumanoidRenderState) state).leftArmPose == HumanoidModel.ArmPose.SPEAR || attackArm == HumanoidArm.LEFT && getAttackTime((HumanoidRenderState) state) > 0.0f ? 0.0f : swimAmount;
            if (!((HumanoidRenderState) state).isUsingItem) {
                if (swimPos < 14.0f) {
                    this.leftArm.xRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.xRot, 0.0f);
                    this.rightArm.xRot = Mth.lerp(rightArmSwimAmount, this.rightArm.xRot, 0.0f);
                    this.leftArm.yRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.yRot, (float) Math.PI);
                    this.rightArm.yRot = Mth.lerp(rightArmSwimAmount, this.rightArm.yRot, (float) Math.PI);
                    this.leftArm.zRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.zRot, (float) Math.PI + 1.8707964f * this.quadraticArmUpdate(swimPos) / this.quadraticArmUpdate(14.0f));
                    this.rightArm.zRot = Mth.lerp(rightArmSwimAmount, this.rightArm.zRot, (float) Math.PI - 1.8707964f * this.quadraticArmUpdate(swimPos) / this.quadraticArmUpdate(14.0f));
                } else if (swimPos >= 14.0f && swimPos < 22.0f) {
                    float internalSwimPos = (swimPos - 14.0f) / 8.0f;
                    this.leftArm.xRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.xRot, 1.5707964f * internalSwimPos);
                    this.rightArm.xRot = Mth.lerp(rightArmSwimAmount, this.rightArm.xRot, 1.5707964f * internalSwimPos);
                    this.leftArm.yRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.yRot, (float) Math.PI);
                    this.rightArm.yRot = Mth.lerp(rightArmSwimAmount, this.rightArm.yRot, (float) Math.PI);
                    this.leftArm.zRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.zRot, 5.012389f - 1.8707964f * internalSwimPos);
                    this.rightArm.zRot = Mth.lerp(rightArmSwimAmount, this.rightArm.zRot, 1.2707963f + 1.8707964f * internalSwimPos);
                } else if (swimPos >= 22.0f && swimPos < 26.0f) {
                    float internalSwimPos = (swimPos - 22.0f) / 4.0f;
                    this.leftArm.xRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.xRot, 1.5707964f - 1.5707964f * internalSwimPos);
                    this.rightArm.xRot = Mth.lerp(rightArmSwimAmount, this.rightArm.xRot, 1.5707964f - 1.5707964f * internalSwimPos);
                    this.leftArm.yRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.yRot, (float) Math.PI);
                    this.rightArm.yRot = Mth.lerp(rightArmSwimAmount, this.rightArm.yRot, (float) Math.PI);
                    this.leftArm.zRot = Mth.rotLerpRad(leftArmSwimAmount, this.leftArm.zRot, (float) Math.PI);
                    this.rightArm.zRot = Mth.lerp(rightArmSwimAmount, this.rightArm.zRot, (float) Math.PI);
                }
            }
            float amplitude = 0.3f;
            float slowdown = 0.33333334f;
            this.leftLeg.xRot = Mth.lerp(swimAmount, this.leftLeg.xRot, 0.3f * Mth.cos(animationPos * 0.33333334f + (float) Math.PI));
            this.rightLeg.xRot = Mth.lerp(swimAmount, this.rightLeg.xRot, 0.3f * Mth.cos(animationPos * 0.33333334f));
        }
    }

    private void poseRightArm(AvatarRenderState state) {
        switch (((HumanoidRenderState) state).rightArmPose.ordinal()) {
            case 0: {
                this.rightArm.yRot = 0.0f;
                break;
            }
            case 2: {
                this.poseBlockingArm(this.rightArm, true);
                break;
            }
            case 1: {
                this.rightArm.xRot = this.rightArm.xRot * 0.5f - 0.31415927f;
                this.rightArm.yRot = 0.0f;
                break;
            }
            case 4: {
                this.rightArm.xRot = this.rightArm.xRot * 0.5f - (float) Math.PI;
                this.rightArm.yRot = 0.0f;
                break;
            }
            case 10: {
                //? if >=26.3 {
                //?} else {
                /*SpearAnimations.thirdPersonHandUse(this.rightArm, this.head, true,
                        ((ArmedEntityRenderState) state).getUseItemStackForArm(HumanoidArm.RIGHT), state);
                *///?}
                break;
            }
            case 3: {
                this.rightArm.yRot = -0.1f + this.head.yRot;
                this.leftArm.yRot = 0.1f + this.head.yRot + 0.4f;
                this.rightArm.xRot = -1.5707964f + this.head.xRot;
                this.leftArm.xRot = -1.5707964f + this.head.xRot;
                break;
            }
            case 5: {
                AnimationUtils.animateCrossbowCharge(this.rightArm, this.leftArm, ((HumanoidRenderState) state).maxCrossbowChargeDuration, ((HumanoidRenderState) state).ticksUsingItem, true);
                break;
            }
            case 6: {
                AnimationUtils.animateCrossbowHold(this.rightArm, this.leftArm, this.head, true);
                break;
            }
            case 9: {
                this.rightArm.xRot = this.rightArm.xRot * 0.5f - 0.62831855f;
                this.rightArm.yRot = 0.0f;
                break;
            }
            case 7: {
                this.rightArm.xRot = Mth.clamp(this.head.xRot - 1.9198622f - (((HumanoidRenderState) state).isCrouching ? 0.2617994f : 0.0f), -2.4f, 3.3f);
                this.rightArm.yRot = this.head.yRot - 0.2617994f;
                break;
            }
            case 8: {
                this.rightArm.xRot = Mth.clamp(this.head.xRot, -1.2f, 1.2f) - 1.4835298f;
                this.rightArm.yRot = this.head.yRot - 0.5235988f;
            }
        }
    }

    private void poseLeftArm(AvatarRenderState state) {
        switch (((HumanoidRenderState) state).leftArmPose.ordinal()) {
            case 0: {
                this.leftArm.yRot = 0.0f;
                break;
            }
            case 2: {
                this.poseBlockingArm(this.leftArm, false);
                break;
            }
            case 1: {
                this.leftArm.xRot = this.leftArm.xRot * 0.5f - 0.31415927f;
                this.leftArm.yRot = 0.0f;
                break;
            }
            case 4: {
                this.leftArm.xRot = this.leftArm.xRot * 0.5f - (float) Math.PI;
                this.leftArm.yRot = 0.0f;
                break;
            }
            case 10: {
                //? if >=26.3 {
                //?} else {
                /*SpearAnimations.thirdPersonHandUse(this.leftArm, this.head, false,
                        ((ArmedEntityRenderState) state).getUseItemStackForArm(HumanoidArm.LEFT), state);
                *///?}
                break;
            }
            case 3: {
                this.rightArm.yRot = -0.1f + this.head.yRot - 0.4f;
                this.leftArm.yRot = 0.1f + this.head.yRot;
                this.rightArm.xRot = -1.5707964f + this.head.xRot;
                this.leftArm.xRot = -1.5707964f + this.head.xRot;
                break;
            }
            case 5: {
                AnimationUtils.animateCrossbowCharge(this.rightArm, this.leftArm, ((HumanoidRenderState) state).maxCrossbowChargeDuration, ((HumanoidRenderState) state).ticksUsingItem, false);
                break;
            }
            case 6: {
                AnimationUtils.animateCrossbowHold(this.rightArm, this.leftArm, this.head, false);
                break;
            }
            case 9: {
                this.leftArm.xRot = this.leftArm.xRot * 0.5f - 0.62831855f;
                this.leftArm.yRot = 0.0f;
                break;
            }
            case 7: {
                this.leftArm.xRot = Mth.clamp(this.head.xRot - 1.9198622f - (((HumanoidRenderState) state).isCrouching ? 0.2617994f : 0.0f), -2.4f, 3.3f);
                this.leftArm.yRot = this.head.yRot + 0.2617994f;
                break;
            }
            case 8: {
                this.leftArm.xRot = Mth.clamp(this.head.xRot, -1.2f, 1.2f) - 1.4835298f;
                this.leftArm.yRot = this.head.yRot + 0.5235988f;
            }
        }
    }

    private void poseBlockingArm(ModelPart arm, boolean right) {
        arm.xRot = arm.xRot * 0.5f - 0.9424779f + Mth.clamp(this.head.xRot, -1.3962634f, 0.43633232f);
        arm.yRot = (right ? -30.0f : 30.0f) * ((float) Math.PI / 180) + Mth.clamp(this.head.yRot, -0.5235988f, 0.5235988f);
    }

    protected void setupAttackAnimation(AvatarRenderState state) {
        float attackTime = getAttackTime((HumanoidRenderState) state);
        if (attackTime <= 0.0f) {
            return;
        }
        this.body.yRot = Mth.sin(Mth.sqrt(attackTime) * ((float) Math.PI * 2)) * 0.2f;
        if (getAttackArm((HumanoidRenderState) state) == HumanoidArm.LEFT) {
            this.body.yRot *= -1.0f;
        }
        this.rightArm.yRot += this.body.yRot;
        this.leftArm.yRot += this.body.yRot;
        this.leftArm.xRot += this.body.yRot;
        switch (getSwingType((HumanoidRenderState) state)) {
            case WHACK: {
                float swing = Ease.outQuart(attackTime);
                float aa = Mth.sin(swing * (float) Math.PI);
                float bb = Mth.sin(attackTime * (float) Math.PI) * -(this.head.xRot - 0.7f) * 0.75f;
                ModelPart attackArm = this.getArm(getAttackArm((HumanoidRenderState) state));
                attackArm.xRot -= aa * 1.2f + bb;
                attackArm.yRot += this.body.yRot * 2.0f;
                attackArm.zRot += Mth.sin(attackTime * (float) Math.PI) * -0.4f;
                break;
            }
            case NONE: {
                break;
            }
            case STAB: {
                Animations.thirdPersonAttackHand(this, state);
            }
        }
    }

    private float quadraticArmUpdate(float x) {
        return -65.0f * x + x * x;
    }

    //? if fabric {
    @Environment(value=EnvType.CLIENT)
     //? }
    public static enum ArmPose {
        EMPTY(false, false),
        ITEM(false, false),
        BLOCK(false, false),
        BOW_AND_ARROW(true, true),
        THROW_TRIDENT(false, true),
        CROSSBOW_CHARGE(true, true),
        CROSSBOW_HOLD(true, true),
        SPYGLASS(false, false),
        TOOT_HORN(false, false),
        BRUSH(false, false),
        SPEAR(false, true) {
            @Override
            public <S extends ArmedEntityRenderState> void animateUseItem(S state, PoseStack poseStack, float ticksUsingItem, HumanoidArm arm, ItemStack actualItem) {
                SpearAnimations.thirdPersonUseItem(state, poseStack, ticksUsingItem, arm, actualItem);
            }
        };

        private final boolean twoHanded;
        private final boolean affectsOffhandPose;

        private ArmPose(boolean twoHanded, boolean affectsOffhandPose) {
            this.twoHanded = twoHanded;
            this.affectsOffhandPose = affectsOffhandPose;
        }

        public boolean isTwoHanded() {
            return this.twoHanded;
        }

        public boolean affectsOffhandPose() {
            return this.affectsOffhandPose;
        }

        public <S extends ArmedEntityRenderState> void animateUseItem(S state, PoseStack poseStack, float ticksUsingItem, HumanoidArm arm, ItemStack actualItem) {
        }
    }
}