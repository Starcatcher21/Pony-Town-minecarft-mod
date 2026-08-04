package com.github.starcatcher21.ponytown.models;

import com.github.starcatcher21.ponytown.Globals;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;

public class PupilRightModel<S extends AvatarRenderState> extends EntityModel<S> {
    private final ModelPart hat;
    private final ModelPart variant0;

    public PupilRightModel(ModelPart root) {
        super(root);
        this.hat = root.getChild("hat");
        this.variant0 = this.hat.getChild("variant_0");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offset(-0F, 8.5F, -10.004F));

        hat.addOrReplaceChild("variant_0", CubeListBuilder.create()
                        .texOffs(6, 25).addBox(-3.11F, -13.5F, -3.996F, 0.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, Globals.BodyTextureSize, Globals.BodyTextureSize);
    }

    @Override
    public void setupAnim(S state) {
        this.variant0.visible = true;

        this.root.visible = !state.isInvisible;

        this.hat.xRot = state.xRot * ((float)Math.PI / 180F);
        this.hat.yRot = state.yRot * ((float)Math.PI / 180F);

        if (state.isFallFlying) {
            this.hat.xRot = -0.7853982f;
        } else if (state.swimAmount > 0.0f) {
            this.hat.xRot = Mth.rotLerpRad(state.swimAmount, this.hat.xRot, -0.7853982f);
        }
    }

}