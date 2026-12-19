package com.github.starcatcher21.ponycraft.models;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class CutiemarkModel extends EntityModel<AvatarRenderState> {
    public final ModelPart bodyV0;

    public CutiemarkModel(ModelPart root) {
        super(root);
        this.bodyV0 = root.getChild("body_v0");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body_v0", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-4.0F, -4.0F, -10.0F, 8.0F, 8.0F, 17.0F, new CubeDeformation(0.06F)), PartPose.ZERO);
        
        return LayerDefinition.create(mesh, 64, 64);
    }
}