package com.github.starcatcher21.ponycraft.models;

import com.github.starcatcher21.ponycraft.Globals;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class HornModel<S extends AvatarRenderState> extends EntityModel<S> {

    public HornModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition variant_0 = hat.addOrReplaceChild("variant_0", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition variant_1 = hat.addOrReplaceChild("variant_1", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition color_1_0_v1 = variant_1.addOrReplaceChild("color_1_0", CubeListBuilder.create(), PartPose.offset(0.01F, -15.7F, -0.496F));
        color_1_0_v1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 1.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.7588F, -1.3681F, 0.3491F, 0.0F, 0.0F));
        color_1_0_v1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 1.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.8794F, -0.684F, 0.3491F, 0.0F, 0.0F));
        color_1_0_v1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 1.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3491F, 0.0F, 0.0F));
        PartDefinition color_2_0_v1 = variant_1.addOrReplaceChild("color_2_0", CubeListBuilder.create(), PartPose.offset(0.01F, -19.4588F, -1.8641F));
        color_2_0_v1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 1.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.8191F, 1.0261F, 0.3491F, 0.0F, 0.0F));
        color_2_0_v1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 1.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9397F, 0.342F, 0.3491F, 0.0F, 0.0F));

        PartDefinition variant_2 = hat.addOrReplaceChild("variant_2", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition color_1_0_v2 = variant_2.addOrReplaceChild("color_1_0", CubeListBuilder.create(), PartPose.offset(0.01F, -15.2F, -0.496F));
        color_1_0_v2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(1.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.6036F, 0.6901F, -0.6109F, 0.0F, 0.0F));
        color_1_0_v2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(1.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5561F, 3.3886F, -1.4399F, 0.0F, 0.0F));
        PartDefinition color_2_0_v2 = variant_2.addOrReplaceChild("color_2_0", CubeListBuilder.create(), PartPose.offset(0.01F, -19.4588F, -1.8641F));
        color_2_0_v2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.01F))
                .texOffs(0, 0).addBox(1.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-1.0F, 4.4999F, 3.1993F, -1.0036F, 0.0F, 0.0F));


        return LayerDefinition.create(meshdefinition, Globals.ManeTextureSize, Globals.ManeTextureSize);
    }
}