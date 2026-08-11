package com.github.starcatcher21.ponytown.models;

import com.github.starcatcher21.ponytown.CustomRenderState;
import com.github.starcatcher21.ponytown.Globals;
import com.github.starcatcher21.ponytown.SkinManager;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.util.Mth;

public class TailModel<S extends AvatarRenderState> extends EntityModel<S> {
    private final ModelPart hat;
    private final ModelPart variant0;
    private final ModelPart variant1;

    public TailModel(ModelPart root) {
        super(root);
        this.hat = root.getChild("hat");
        this.variant0 = this.hat.getChild("variant_0");
        this.variant1 = this.hat.getChild("variant_1");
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

        hat.addOrReplaceChild("variant_1", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.0F, -21.0F, -11.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.05F))
                .texOffs(0, 12).addBox(-1.0F, -19.0F, -9.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.05F))
                .texOffs(0, 12).addBox(-1.0F, -17.0F, -8.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.05F))
                .texOffs(0, 22).addBox(-1.0F, -19.0F, 0.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.05F))
                .texOffs(20, 20).addBox(-1.0F, -15.0F, -6.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.05F))
                .texOffs(20, 20).addBox(-1.0F, -13.0F, -7.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.05F))
                .texOffs(8, 22).addBox(-1.0F, -14.0F, -9.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.05F))
                .texOffs(20, 12).addBox(-1.0F, -23.0F, -9.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.05F)), PartPose.ZERO);

        return LayerDefinition.create(meshdefinition, Globals.TailTextureSize, Globals.TailTextureSize);
    }

    @Override
    public void setupAnim(S state) {
        String uuid = null;
        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
        }
        int variant = 0;
        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            variant = SkinManager.CACHE.get(uuid).TailVariant;
        }

        this.variant0.visible = (variant == 0);
        this.variant1.visible = (variant == 1);

        this.root.visible = !state.isInvisible;
    }
}