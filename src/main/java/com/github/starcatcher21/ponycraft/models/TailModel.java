package com.github.starcatcher21.ponycraft.models;

import com.github.starcatcher21.ponycraft.Globals;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class TailModel<S extends AvatarRenderState> extends EntityModel<S> {
    public TailModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        hat.addOrReplaceChild("variant_0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.0F, -21.0F, -11.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 20).addBox(-1.0F, -19.0F, -9.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(20, 0).addBox(-1.0F, -17.0F, -8.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(20, 8).addBox(-1.0F, -15.0F, -6.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(20, 14).addBox(-1.0F, -13.0F, -7.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(18, 20).addBox(-1.0F, -14.0F, -9.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 10).addBox(-1.0F, -23.0F, -13.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        hat.addOrReplaceChild("variant_1", CubeListBuilder.create().texOffs(0, 10).addBox(-1.0F, -21.0F, -11.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(18, 10).addBox(-1.0F, -19.0F, -10.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 19).addBox(-1.0F, -17.0F, -9.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(16, 19).addBox(-1.0F, -15.0F, -8.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(20, 0).addBox(-1.0F, -13.0F, -6.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 27).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-1.0F, -23.0F, -13.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        hat.addOrReplaceChild("variant_2", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -23.0F, -11.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        PartDefinition variant_3 = hat.addOrReplaceChild("variant_3", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -23.0F, -11.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        variant_3.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7071F, -21.1213F, -10.0F, 0.0F, 0.0F, -0.7854F));
        variant_3.addOrReplaceChild("body_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7071F, -21.1213F, -10.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition variant_4 = hat.addOrReplaceChild("variant_4", CubeListBuilder.create(), PartPose.ZERO);



        return LayerDefinition.create(meshdefinition, Globals.TailTextureSize, Globals.TailTextureSize);
    }
}