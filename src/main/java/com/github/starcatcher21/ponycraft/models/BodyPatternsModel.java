package com.github.starcatcher21.ponycraft.models;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class BodyPatternsModel extends EntityModel<AvatarRenderState> {
    public final ModelPart bodyV0;
    public final ModelPart headV0;
    public final ModelPart rightArmV0;
    public final ModelPart leftArmV0;
    public final ModelPart rightLegV0;
    public final ModelPart leftLegV0;
    public final ModelPart rightArmHoofV0;
    public final ModelPart leftArmHoofV0;
    public final ModelPart rightLegHoofV0;
    public final ModelPart leftLegHoofV0;

    public BodyPatternsModel(ModelPart root) {
        super(root);
        this.bodyV0 = root.getChild("body_v0");
        this.headV0 = root.getChild("head_v0");
        this.leftArmV0 = root.getChild("left_arm_v0");
        this.rightArmV0 = root.getChild("right_arm_v0");
        this.leftLegV0 = root.getChild("left_leg_v0");
        this.rightLegV0 = root.getChild("right_leg_v0");
        this.leftArmHoofV0 = root.getChild("left_arm_hoof_v0");
        this.rightArmHoofV0 = root.getChild("right_arm_hoof_v0");
        this.leftLegHoofV0 = root.getChild("left_leg_hoof_v0");
        this.rightLegHoofV0 = root.getChild("right_leg_hoof_v0");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body_v0", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-4.0F, -4.0F, -10.0F, 8.0F, 8.0F, 17.0F, new CubeDeformation(0.06F)), PartPose.ZERO);

        root.addOrReplaceChild("head_v0", CubeListBuilder.create().texOffs(0, 25).addBox(-2.99F, -13.5F, -3.996F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.01F))
                .texOffs(16, 41).addBox(-2.04F, -8.5F, -0.996F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(50, 0).addBox(-2.54F, -16.5F, 1.994F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.01F))
                .texOffs(16, 37).addBox(0.56F, -16.5F, 1.994F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.01F))
                .texOffs(48, 45).addBox(-1.99F, -11.5F, -6.996F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("left_arm_v0", CubeListBuilder.create().texOffs(26, 25)
                .addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("right_arm_v0", CubeListBuilder.create().texOffs(0, 37)
                .addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("left_leg_v0", CubeListBuilder.create().texOffs(32, 41)
                .addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("right_leg_v0", CubeListBuilder.create().texOffs(42, 25)
                .addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("left_arm_hoof_v0", CubeListBuilder.create().texOffs(26, 25)
                .addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("right_arm_hoof_v0", CubeListBuilder.create().texOffs(0, 37)
                .addBox(-2.0F, -1.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("left_leg_hoof_v0", CubeListBuilder.create().texOffs(32, 41)
                .addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        root.addOrReplaceChild("right_leg_hoof_v0", CubeListBuilder.create().texOffs(42, 25)
                .addBox(-2.0F, 2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(48, 38).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.ZERO);

        return LayerDefinition.create(mesh, 64, 64);
    }
}