package com.github.starcatcher21.ponytown.mixin;

import com.github.starcatcher21.ponytown.Globals;
import com.github.starcatcher21.ponytown.SkinManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;

@Mixin(PlayerInfo.class)
public abstract class SkinMixin {
    private static ArrayList<String> uuids = new ArrayList<>();
    private static int timeout = 0;

    @Shadow
    @Final
    private GameProfile profile;

    @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true)
    private void skins(CallbackInfoReturnable cir) {
        String uuid = this.profile.id().toString();
        if (!SkinManager.CACHE.containsKey(uuid)) {
            SkinManager.CACHE.put(uuid, Globals.DefaultPony());
//        } else {
//            if (timeout <= 0) {
//                if (!uuids.contains(uuid)) {
//                    SkinManager.fetchRemoteSkins();
//                    uuids.add(uuid);
//                    timeout = 12000;
//                }
//            } else {
//                timeout -= 1;
//            }
        }
        cir.setReturnValue(Globals.DefaultSkin);
    }
}