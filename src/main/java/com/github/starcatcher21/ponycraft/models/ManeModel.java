package com.github.starcatcher21.ponycraft.models;

import com.github.starcatcher21.ponycraft.Globals;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class ManeModel<S extends AvatarRenderState> extends EntityModel<S> {

    public ManeModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        // Variant 0 (Default)
        hat.addOrReplaceChild("variant_0", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1.0F, -17.5F, -5.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(-3.0F, -16.5F, -6.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(26, 6).addBox(-3.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(26, 6).addBox(1.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(1.0F, -16.5F, -6.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        hat.addOrReplaceChild("back_variant_0", CubeListBuilder.create()
                .texOffs(24, 25).addBox(-1.0F, -13.5F, 3.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        hat.addOrReplaceChild("back_variant_1", CubeListBuilder.create().texOffs(0, 6).addBox(-1.0F, -13.5F, 3.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 6).addBox(1.0F, -8.5F, 3.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(1.75F, -6.5F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        hat.addOrReplaceChild("back_variant_2", CubeListBuilder.create(), PartPose.ZERO);

        // Variant 1
        hat.addOrReplaceChild("variant_1", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1.0F, -17.5F, -5.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(-3.0F, -16.5F, -6.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(26, 6).addBox(-3.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        PartDefinition variant_2 = hat.addOrReplaceChild("variant_2", CubeListBuilder.create(), PartPose.ZERO);

        variant_2.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(3, 3).addBox(-1.0F, -4.0F, -2.0F, 2.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(27, 3).addBox(-3.0F, -3.0F, -3.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(27, 37).addBox(-3.0F, 0.0F, -5.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(4, 18).addBox(-5.0F, 3.0F, -5.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(25, 27).addBox(-5.0F, 5.0F, -5.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(3, 28).addBox(-4.0F, 8.0F, -5.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(38, 36).addBox(-3.0F, 12.0F, -5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(11, 37).addBox(-3.0F, 10.0F, -5.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(26, 18).addBox(-5.0F, 1.0F, -3.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(3, 28).addBox(-5.0F, -1.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.5F, 0.0F));

        variant_2.addOrReplaceChild("color_2_0", CubeListBuilder.create().texOffs(4, 29).addBox(-1.0F, -3.0F, 6.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(7, 7).addBox(3.0F, -6.0F, 6.0F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(28, 4).addBox(1.0F, -5.0F, 5.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(25, 35).addBox(1.0F, -2.0F, 3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(5, 19).addBox(-1.0F, 1.0F, 2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(26, 28).addBox(-1.0F, 3.0F, 3.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(4, 29).addBox(0.0F, 6.0F, 3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(38, 36).addBox(1.0F, 10.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 10).addBox(1.0F, 12.0F, 5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(11, 37).addBox(1.0F, 8.0F, 3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(26, 18).addBox(-1.0F, -1.0F, 4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -11.5F, -11.0F));

        PartDefinition variant_3 = hat.addOrReplaceChild("variant_3", CubeListBuilder.create(), PartPose.ZERO);

        variant_3.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(3, 3).addBox(-1.0F, -4.0F, -2.0F, 2.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(27, 3).addBox(1.0F, -3.0F, -3.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(27, 37).addBox(1.0F, 0.0F, -5.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(4, 18).addBox(3.0F, 3.0F, -5.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(25, 27).addBox(3.0F, 5.0F, -5.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(3, 28).addBox(2.0F, 8.0F, -5.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(38, 36).addBox(1.0F, 12.0F, -5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(11, 37).addBox(1.0F, 10.0F, -5.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(26, 18).addBox(3.0F, 1.0F, -3.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(3, 28).addBox(3.0F, -1.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.5F, 0.0F));

        variant_3.addOrReplaceChild("color_2_0", CubeListBuilder.create().texOffs(4, 29).addBox(7.0F, -3.0F, 6.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(7, 7).addBox(3.0F, -6.0F, 6.0F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(28, 4).addBox(5.0F, -5.0F, 5.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(25, 35).addBox(5.0F, -2.0F, 3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(5, 19).addBox(7.0F, 1.0F, 2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(26, 28).addBox(7.0F, 3.0F, 3.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(4, 29).addBox(6.0F, 6.0F, 3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(38, 36).addBox(5.0F, 10.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 10).addBox(5.0F, 12.0F, 5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(11, 37).addBox(5.0F, 8.0F, 3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(26, 18).addBox(7.0F, -1.0F, 4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -11.5F, -11.0F));

        hat.addOrReplaceChild("variant_4", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.0F, -16.5F, -5.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, -4.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, -3.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(-1.0F, -16.5F, -2.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, 0.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(-1.0F, -16.5F, 1.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, 2.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(-1.0F, -16.5F, 4.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, 3.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 9).addBox(-1.0F, -18.0F, 5.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 9).addBox(-1.0F, -18.0F, 2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 9).addBox(-1.0F, -18.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 9).addBox(-1.0F, -18.0F, -4.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        PartDefinition variant_4 = hat.addOrReplaceChild("variant_4", CubeListBuilder.create().texOffs(14, 0).addBox(-1.0F, -16.5F, -5.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, -4.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(-1.0F, -16.5F, -2.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(-1.0F, -16.5F, 1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, 2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(-1.0F, -16.5F, 4.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 5).addBox(-1.0F, -15.5F, 3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        variant_4.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(8, 9).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.8536F, -3.9393F, -0.7854F, 0.0F, 0.0F));
        variant_4.addOrReplaceChild("color_1_1", CubeListBuilder.create().texOffs(8, 9).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.8536F, -0.9393F, -0.7854F, 0.0F, 0.0F));
        variant_4.addOrReplaceChild("color_1_2", CubeListBuilder.create().texOffs(8, 9).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.8536F, 2.0607F, -0.7854F, 0.0F, 0.0F));
        variant_4.addOrReplaceChild("color_1_3", CubeListBuilder.create().texOffs(8, 9).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.8536F, 5.0607F, -0.7854F, 0.0F, 0.0F));

        PartDefinition variant_5 = hat.addOrReplaceChild("variant_5", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -14.5F, -5.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 4).addBox(-1.0F, -14.5F, -4.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 4).addBox(-1.0F, -14.5F, -3.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 4).addBox(-1.0F, -14.5F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 6).addBox(-1.0F, -14.5F, -2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 4).addBox(-1.0F, -14.5F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 6).addBox(-1.0F, -14.5F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 4).addBox(-1.0F, -14.5F, 2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 6).addBox(-1.0F, -14.5F, 4.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 4).addBox(-1.0F, -14.5F, 3.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        variant_5.addOrReplaceChild("color_1_0", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0339F, -15.4005F, 5.2562F, -0.5754F, -0.7654F, -1.0766F));
        variant_5.addOrReplaceChild("color_1_1", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.116F, -15.2563F, 4.3154F, -0.7572F, -0.3775F, -0.3719F));
        variant_5.addOrReplaceChild("color_2_0", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0339F, -15.4005F, 2.7562F, -0.5754F, -0.7654F, -1.0766F));
        variant_5.addOrReplaceChild("color_2_1", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.116F, -15.2563F, 1.8154F, -0.7572F, -0.3775F, -0.3719F));
        variant_5.addOrReplaceChild("color_1_2", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.116F, -15.2563F, -0.4346F, -0.7572F, -0.3775F, -0.3719F));
        variant_5.addOrReplaceChild("color_1_3", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0339F, -15.4005F, 0.5062F, -0.5754F, -0.7654F, -1.0766F));
        variant_5.addOrReplaceChild("color_2_2", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0339F, -15.4005F, -1.7438F, -0.5754F, -0.7654F, -1.0766F));
        variant_5.addOrReplaceChild("color_2_3", CubeListBuilder.create().texOffs(8, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.116F, -15.2563F, -2.6846F, -0.7572F, -0.3775F, -0.3719F));


        PartDefinition variant_6 = hat.addOrReplaceChild("variant_6", CubeListBuilder.create(), PartPose.ZERO);





        return LayerDefinition.create(meshdefinition, Globals.ManeTextureSize, Globals.ManeTextureSize);
    }
}