package com.github.starcatcher21.ponytown.models;

import com.github.starcatcher21.ponytown.CustomRenderState;
import com.github.starcatcher21.ponytown.Globals;
import com.github.starcatcher21.ponytown.PonySkin;
import com.github.starcatcher21.ponytown.SkinManager;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;

public class ManeModel<S extends AvatarRenderState> extends EntityModel<S> {
    private final ModelPart hat;
    private final ModelPart variant0;
    private final ModelPart variant1;
    private final ModelPart variant2;
    private final ModelPart variant3;

    public ManeModel(ModelPart root) {
        super(root);
        this.hat = root.getChild("hat");
        this.variant0 = this.hat.getChild("variant_0");
        this.variant1 = this.hat.getChild("variant_1");
        this.variant2 = this.hat.getChild("variant_2");
        this.variant3 = this.hat.getChild("variant_3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(-0.01F, 8.5F, -10.004F));

        // Variant 0 (Default)
        hat.addOrReplaceChild("variant_0", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1.0F, -17.5F, -5.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(24, 25).addBox(-1.0F, -13.5F, 3.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(-3.0F, -16.5F, -6.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(26, 6).addBox(-3.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(26, 6).addBox(1.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(1.0F, -16.5F, -6.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        // Variant 1
        hat.addOrReplaceChild("variant_1", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1.0F, -17.5F, -5.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(24, 25).addBox(-1.0F, -13.5F, 3.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 26).addBox(-3.0F, -16.5F, -6.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(26, 6).addBox(-3.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        hat.addOrReplaceChild("variant_2", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -17.5F, -5.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 34).addBox(-1.0F, -13.5F, 3.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 0).addBox(-3.0F, -16.5F, -6.0F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(24, 34).addBox(-3.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 14).addBox(-5.0F, -10.5F, -9.0F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(22, 24).addBox(-5.0F, -8.5F, -8.0F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 25).addBox(-4.0F, -5.5F, -8.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(36, 34).addBox(-3.0F, -1.5F, -7.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(24, 10).addBox(-3.0F, 0.5F, -6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 34).addBox(-3.0F, -3.5F, -8.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(22, 14).addBox(-5.0F, -12.5F, -7.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 25).addBox(-5.0F, -14.5F, -5.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        hat.addOrReplaceChild("variant_3", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -17.5F, -5.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 34).addBox(-1.0F, -13.5F, 3.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 0).addBox(1.0F, -16.5F, -6.0F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(24, 34).addBox(1.0F, -13.5F, -8.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 14).addBox(3.0F, -10.5F, -9.0F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(22, 24).addBox(3.0F, -8.5F, -8.0F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 25).addBox(2.0F, -5.5F, -8.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(36, 34).addBox(1.0F, -1.5F, -7.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(24, 10).addBox(1.0F, 0.5F, -6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 34).addBox(1.0F, -3.5F, -8.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(22, 14).addBox(3.0F, -12.5F, -7.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 25).addBox(3.0F, -14.5F, -5.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, Globals.ManeTextureSize, Globals.ManeTextureSize);
    }

    @Override
    public void setupAnim(S state) {
        String uuid = null;
        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        int variant = 0;
        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            variant = SkinManager.CACHE.get(uuid).ManeVariant;
        }

        this.variant0.visible = (variant == 0);
        this.variant1.visible = (variant == 1);
        this.variant2.visible = (variant == 2);
        this.variant3.visible = (variant == 3);

        this.root.visible = !state.isInvisible;


        // Sync mane rotations with the player's head rotations
        this.hat.xRot = state.xRot * ((float)Math.PI / 180F);
        this.hat.yRot = state.yRot * ((float)Math.PI / 180F);

        // Inherit flying/swimming state adjustments
        if (state.isFallFlying) {
            this.hat.xRot = -0.7853982f;
        } else if (state.swimAmount > 0.0f) {
            this.hat.xRot = Mth.rotLerpRad(state.swimAmount, this.hat.xRot, -0.7853982f);
        }
    }
}