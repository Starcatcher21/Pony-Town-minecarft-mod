package com.github.starcatcher21.ponycraft.models;

import com.github.starcatcher21.ponycraft.CustomRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class WingsModel extends EntityModel<AvatarRenderState> {

    public WingsModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition variant_0 = hat.addOrReplaceChild("variant_0", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition variant_1 = hat.addOrReplaceChild("variant_1", CubeListBuilder.create(), PartPose.ZERO);
        variant_1.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(0, 0).addBox(2.0F, -21.0F, -7.0F, 2.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-8.0F, -21.0F, -7.0F, 2.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(18, 12).addBox(2.0F, -21.0F, 8.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(18, 12).addBox(-8.0F, -21.0F, 8.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 17.0F, 1.0F));
        variant_1.addOrReplaceChild("color_2_0", CubeListBuilder.create().texOffs(0, 12).addBox(2.0F, -21.0F, -7.0F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 12).addBox(12.0F, -21.0F, -7.0F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, 17.0F, 9.0F));

        PartDefinition variant_2 = hat.addOrReplaceChild("variant_2", CubeListBuilder.create(), PartPose.ZERO);
        variant_2.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(0, 0).addBox(2.0F, -21.0F, -7.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-8.0F, -21.0F, -7.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 17.0F, 1.0F));
        variant_2.addOrReplaceChild("color_2_0", CubeListBuilder.create().texOffs(0, 10).addBox(2.0F, -21.0F, -9.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 10).addBox(12.0F, -21.0F, -9.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, 17.0F, 9.0F));

        PartDefinition fly_variant_1 = hat.addOrReplaceChild("fly_variant_1", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition color_1_0 = fly_variant_1.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(0, 0).addBox(-0.25F, -0.75F, -6.5F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(4.25F, -3.25F, 0.5F));
        PartDefinition color_2_0 = color_1_0.addOrReplaceChild("color_2_0", CubeListBuilder.create().texOffs(0, 9).addBox(-0.75F, -0.5F, -4.75F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(7.5F, -0.25F, -1.75F));
        PartDefinition color_1_2 = color_2_0.addOrReplaceChild("color_1_2", CubeListBuilder.create().texOffs(0, 25).addBox(-0.5F, -0.5F, -5.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(5.75F, 0.0F, 0.25F));
        PartDefinition color_1_1 = fly_variant_1.addOrReplaceChild("color_1_1", CubeListBuilder.create().texOffs(0, 0).addBox(-6.75F, -0.75F, -6.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.25F, -3.25F, 0.0F));
        PartDefinition color_2_1 = color_1_1.addOrReplaceChild("color_2_1", CubeListBuilder.create().texOffs(0, 17).addBox(-6.5F, -0.75F, -6.75F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.25F, 0.0F, 0.75F));
        PartDefinition color_1_3 = color_2_1.addOrReplaceChild("color_1_3", CubeListBuilder.create().texOffs(22, 25).addBox(-5.5F, -0.5F, -5.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, -0.25F, -1.75F));

        PartDefinition fly_variant_2 = hat.addOrReplaceChild("fly_variant_2", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition color_1_1v2 = fly_variant_2.addOrReplaceChild("color_1_1", CubeListBuilder.create().texOffs(0, 7).addBox(-6.75F, -0.75F, -5.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.25F, -3.25F, -1.0F));
        PartDefinition color_2_1v2 = color_1_1v2.addOrReplaceChild("color_2_1", CubeListBuilder.create().texOffs(0, 20).addBox(-4.5F, -0.5F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.25F, -0.25F, -2.5F));
        PartDefinition color_1_0v2 = fly_variant_2.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(0, 0).addBox(0.25F, -0.75F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(3.75F, -3.25F, -3.0F));
        PartDefinition color_2_0v2 = color_1_0v2.addOrReplaceChild("color_2_0", CubeListBuilder.create().texOffs(0, 14).addBox(0.5F, -0.5F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(6.75F, -0.25F, -0.5F));




        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        super.setupAnim(state);
        if (state instanceof CustomRenderState crs && !crs.ponytown$isOnGround()) {
            float time = state.ageInTicks;
            float sinus = (float) Math.sin(time / 4);

            root.getChild("hat").getChild("fly_variant_1").getChild("color_1_0").setRotation(0, 0, sinus);
            root.getChild("hat").getChild("fly_variant_1").getChild("color_1_1").setRotation(0, 0, -sinus);
            root.getChild("hat").getChild("fly_variant_1").getChild("color_1_0").getChild("color_2_0").setRotation(0, 0, sinus /2);
            root.getChild("hat").getChild("fly_variant_1").getChild("color_1_1").getChild("color_2_1").setRotation(0, 0, -sinus /2);
            root.getChild("hat").getChild("fly_variant_1").getChild("color_1_0").getChild("color_2_0").getChild("color_1_2").setRotation(0, 0, sinus /4 );
            root.getChild("hat").getChild("fly_variant_1").getChild("color_1_1").getChild("color_2_1").getChild("color_1_3").setRotation(0, 0, -sinus /4);

            root.getChild("hat").getChild("fly_variant_2").getChild("color_1_0").setRotation(0, 0, sinus);
            root.getChild("hat").getChild("fly_variant_2").getChild("color_1_1").setRotation(0, 0, -sinus);
            root.getChild("hat").getChild("fly_variant_2").getChild("color_1_0").getChild("color_2_0").setRotation(0, 0, sinus /2);
            root.getChild("hat").getChild("fly_variant_2").getChild("color_1_1").getChild("color_2_1").setRotation(0, 0, -sinus /2);
        }
    }
}