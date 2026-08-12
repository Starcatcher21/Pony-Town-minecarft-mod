package com.github.starcatcher21.ponytown;

import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public class Globals {
    public static int BodyTextureSize = 64;
    public static int TailTextureSize = 64;
    public static int ManeTextureSize = 64;
    public static PlayerSkin DefaultSkin = PlayerSkin.insecure(new ClientAsset.ResourceTexture(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "entity/pony/body")), null, null, PlayerModelType.WIDE);
    public static PonySkin DefaultPony() { return new PonySkin(0xee321f, 0xffd117, 0xffd117, 0xffd117, 0xFFFFFF, 0xee9620, 1, 0, 0, 0, 0, 0xFFFFFF, 0,0xffd117, 0, 0xffffff, 0, 0xffffff, 0xffffff); }
    public static int MANE_VARIANT = 7;
    public static int BACK_MANE_VARIANT = 3;
    public static int TAIL_VARIANT = 5;
    public static int EYES_VARIANT = 5;
    public static int PUPIL_VARIANT = 4;
    public static int BODY_PATTERNS = 4;
    public static int HOOF_VARIANTS = 4;
    public static int WINGS_VARIANTS = 3;
}
