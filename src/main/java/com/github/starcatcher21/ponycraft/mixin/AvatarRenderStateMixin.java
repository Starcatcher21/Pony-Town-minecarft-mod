package com.github.starcatcher21.ponycraft.mixin;

import com.github.starcatcher21.ponycraft.CustomRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public class AvatarRenderStateMixin implements CustomRenderState {
    @Unique
    private String ponytown$playerUuid;

    @Unique
    private int ponytown$playeyrAirTime;

    @Unique
    private boolean ponytown$playeyrOnGround;

    @Unique
    private boolean ponytown$playeyrIsCreative;

    @Override
    public String ponytown$getUuid() {
        return this.ponytown$playerUuid;
    }

    @Override
    public int ponytown$airTime() {
        return ponytown$playeyrAirTime;
    }

    @Override
    public boolean ponytown$isOnGround() {
        return ponytown$playeyrOnGround;
    }

    @Override
    public boolean ponytown$isCreative() {
        return ponytown$playeyrIsCreative;
    }

    @Override
    public void ponytown$setUuid(String uuid) {
        this.ponytown$playerUuid = uuid;
    }

    @Override
    public void ponytown$setAirTIme(int airTime) {
        ponytown$playeyrAirTime = airTime;
    }

    @Override
    public void ponytown$setOnGround(boolean isOnGround) {
        ponytown$playeyrOnGround = isOnGround;
    }

    @Override
    public void ponytown$setCreative(boolean isCreative) {
        ponytown$playeyrIsCreative = isCreative;
    }
}
