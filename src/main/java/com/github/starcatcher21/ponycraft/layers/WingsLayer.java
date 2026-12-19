package com.github.starcatcher21.ponycraft.layers;

import com.github.starcatcher21.ponycraft.*;
import com.github.starcatcher21.ponycraft.models.ModModelLayers;
import com.github.starcatcher21.ponycraft.models.PonyModel;
import com.github.starcatcher21.ponycraft.models.WingsModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class WingsLayer extends RenderLayer<AvatarRenderState, PonyModel> {
    private final WingsModel wingsModel;

    public WingsLayer(RenderLayerParent<AvatarRenderState, PonyModel> parent, EntityRendererProvider.Context context) {
        super(parent);
        this.wingsModel = new WingsModel(context.bakeLayer(ModModelLayers.PLAYER_WINGS));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible) {
            return;
        }

        this.wingsModel.setupAnim(state);

        int tint1 = ARGB.color(0xFF, Globals.DefaultPony().WingsColor);
        int tint2 = ARGB.color(0xFF, Globals.DefaultPony().WingsColor2);
        int variant = Globals.DefaultPony().WingsVariant;
        boolean isOnGround = true;
        int airTIme = 0;
        String uuid = null;

        if (state instanceof CustomRenderState customState) {
            uuid = customState.ponytown$getUuid();
            isOnGround = customState.ponytown$isOnGround();
            airTIme = customState.ponytown$airTime();
        }

        if (uuid != null && SkinManager.CACHE.containsKey(uuid)) {
            PonySkin skin = SkinManager.CACHE.get(uuid);
            tint1 = ARGB.color(0xFF, skin.WingsColor);
            tint2 = ARGB.color(0xFF, skin.WingsColor2);
            variant = skin.WingsVariant;
        }

        boolean fly = isOnGround;

        // Determine variant string prefix based on grounded status
        String variantKey = (fly ? "variant_" : "fly_variant_") + variant;
        String texturePath = "textures/entity/pony/" + (fly ? "wings/" : "wings_fly/") + variant + ".png";


        ModelPart hatPart = this.wingsModel.root().getChild("hat");
        if (!hatPart.hasChild(variantKey)) {
            variantKey = "variant_" + variant;
            texturePath = "textures/entity/pony/wings/" + variant + ".png";
            if (!hatPart.hasChild(variantKey)) {
                return;
            }
        }
        RenderType renderType = this.wingsModel.renderType(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, texturePath));

        ModelPart targetVariantPart = hatPart.getChild(variantKey);
        boolean hasSecondColor = PonySkin.isWingsHaveSecondColor(variant);

        poseStack.pushPose();

        // 1. Attach to player body
        this.getParentModel().body.translateAndRotate(poseStack);

        // 2. Apply root model hierarchy
        this.wingsModel.root().translateAndRotate(poseStack);
        hatPart.translateAndRotate(poseStack);
        targetVariantPart.translateAndRotate(poseStack);

        // 3. Traverse and render nested tree
        renderPartTree(poseStack, submitNodeCollector, targetVariantPart, renderType, lightCoords, tint1, tint2, hasSecondColor, tint1);

        poseStack.popPose();
    }

    private void renderPartTree(PoseStack poseStack, SubmitNodeCollector collector, ModelPart part,
                                RenderType renderType, int lightCoords, int tint1, int tint2,
                                boolean hasSecondColor, int currentTint) {

        for (int i = 0; i < 20; i++) {
            // Process color_1 children
            String c1 = "color_1_" + i;
            if (part.hasChild(c1)) {
                ModelPart child = part.getChild(c1);
                int nextTint = hasSecondColor ? tint1 : currentTint;

                collector.submitModelPart(child, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, nextTint, null);

                poseStack.pushPose();
                child.translateAndRotate(poseStack);
                renderPartTree(poseStack, collector, child, renderType, lightCoords, tint1, tint2, hasSecondColor, nextTint);
                poseStack.popPose();
            }

            // Process color_2 children
            String c2 = "color_2_" + i;
            if (part.hasChild(c2)) {
                ModelPart child = part.getChild(c2);
                int nextTint = hasSecondColor ? tint2 : currentTint;

                collector.submitModelPart(child, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, null, nextTint, null);

                poseStack.pushPose();
                child.translateAndRotate(poseStack);
                renderPartTree(poseStack, collector, child, renderType, lightCoords, tint1, tint2, hasSecondColor, nextTint);
                poseStack.popPose();
            }
        }
    }
}