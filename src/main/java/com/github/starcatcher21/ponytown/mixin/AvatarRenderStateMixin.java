package com.github.starcatcher21.ponytown.mixin;

import com.github.starcatcher21.ponytown.CustomRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public class AvatarRenderStateMixin implements CustomRenderState {
    @Unique
    private String ponytown$playerUuid;

    @Override
    public String ponytown$getUuid() {
        return this.ponytown$playerUuid;
    }

    @Override
    public void ponytown$setUuid(String uuid) {
        this.ponytown$playerUuid = uuid;
    }
}
