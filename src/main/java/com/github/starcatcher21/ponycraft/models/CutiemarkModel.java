package com.github.starcatcher21.ponycraft.models;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

public class CutiemarkModel extends EntityModel<AvatarRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath("ponycraft", "cutiemark"), "main");

    public final ModelPart cutiemarkRight;
    public final ModelPart cutiemarkLeft;

    public CutiemarkModel(ModelPart root) {
        super(root);
        this.cutiemarkRight = root.getChild("cutiemark_right");
        this.cutiemarkLeft  = root.getChild("cutiemark_left");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("cutiemark_right", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-8.0F, -8.0F, -0.1F, 16.0F, 16.0F, 1F),
                PartPose.offsetAndRotation(11.0F, 0.0F, 10.67F,
                        0.0F, -(float) Math.PI / 2.0F, 0.0F));

        root.addOrReplaceChild("cutiemark_left", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-8.0F, -8.0F, -0.1F, 16.0F, 16.0F, 1F),
                PartPose.offsetAndRotation(-11.0F, 0.0F, 10.67F,
                        0.0F, (float) Math.PI / 2.0F, 0.0F));

        return LayerDefinition.create(mesh, 16, 16);
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
    }
}