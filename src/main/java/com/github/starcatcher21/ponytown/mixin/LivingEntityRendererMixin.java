package com.github.starcatcher21.ponytown.mixin;

import com.github.starcatcher21.ponytown.*;
import com.github.starcatcher21.ponytown.layers.BodyPatternsLayer;
import com.github.starcatcher21.ponytown.layers.EyesLayer;
import com.github.starcatcher21.ponytown.layers.ManeLayer;
import com.github.starcatcher21.ponytown.layers.TailLayer;
import com.github.starcatcher21.ponytown.models.ModModelLayers;
import com.github.starcatcher21.ponytown.models.PonyModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.List;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
    @Shadow
    protected M model;

    @Shadow
    @Final
    protected List<RenderLayer<S, M>> layers;

    @Inject(
            method = "<init>",
            at = @At("RETURN")
    )
    private void modifyModelInConstructor(EntityRendererProvider.Context context, M originalModel, float shadow, CallbackInfo ci) {
        // Reassign the field to your custom model or a modified version
        if (originalModel instanceof PlayerModel) {
            @SuppressWarnings("unchecked")
            M customModel = (M) new PonyModel(context.bakeLayer(ModelLayers.PLAYER), model.renderType());
            this.model = customModel;
        }
    }
    @Inject(method = "addLayer", at = @At("HEAD"), cancellable = true)
    private void modifyLayers(RenderLayer<S, M> layer, CallbackInfoReturnable cir) {
        if (layer instanceof WingsLayer || layer instanceof CapeLayer || layer instanceof HumanoidArmorLayer<?,?,?>) {
            cir.cancel();
        }
    }

    @Inject(
            method = "<init>",
            at = @At("RETURN")
    )
    private void addCustomLayers(EntityRendererProvider.Context context, M originalModel, float shadow, CallbackInfo ci) {
        if ((Object) this instanceof AvatarRenderer avatarRenderer) {
            @SuppressWarnings({"rawtypes", "unchecked"})
            List rawLayers = (List) this.layers;
            rawLayers.add(new ManeLayer(avatarRenderer, context));
            rawLayers.add(new TailLayer(avatarRenderer, context));
            rawLayers.add(new EyesLayer(avatarRenderer, context));
            rawLayers.add(new BodyPatternsLayer(avatarRenderer, context));
        }
    }

    @Inject(method = "getModelTint", at = @At("RETURN"), cancellable = true)
    private void tintRed(S state, CallbackInfoReturnable<Integer> cir) {
        if (state instanceof AvatarRenderState) {
            String uuid = null;
            if (state instanceof CustomRenderState customState) {
                uuid = customState.ponytown$getUuid();
            }

            if (uuid != null) {
                PonySkin skin = SkinManager.CACHE.get(uuid);
                if (skin != null) {
                    int tint = ARGB.color(0xFF, skin.BodyColor);
                    cir.setReturnValue(tint);
                    return;
                }
            }

            int tint = ARGB.color(0xFF, Globals.DefaultPony().BodyColor);
            cir.setReturnValue(tint);
        }
    }
}
