package com.github.starcatcher21.ponycraft.payloads;

import com.github.starcatcher21.ponycraft.PonySkin;
import com.github.starcatcher21.ponycraft.PonyCraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record PonySkinPayload(String playerUuid, PonySkin skin) implements CustomPacketPayload {
    public static final Type<PonySkinPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(PonyCraft.MOD_ID, "skin_update"));
    private static final int MAX_CUTIEMARK_BYTES = 262_144;

    public static final StreamCodec<FriendlyByteBuf, PonySkinPayload> CODEC = StreamCodec.of(
            (buf, payload) -> {
                buf.writeUtf(payload.playerUuid);
                buf.writeInt(payload.skin.BodyColor);
                buf.writeInt(payload.skin.ManeColor);
                buf.writeInt(payload.skin.ManeColor2);
                buf.writeInt(payload.skin.ManeVariant);
                buf.writeInt(payload.skin.TailColor);
                buf.writeInt(payload.skin.TailVariant);
                buf.writeInt(payload.skin.EyeColor);
                buf.writeInt(payload.skin.EyeVariant);
                buf.writeInt(payload.skin.PupilColor);
                buf.writeInt(payload.skin.PupilVariant);
                buf.writeInt(payload.skin.BodyPatterns);
                buf.writeInt(payload.skin.BodyPatternsColors);
                buf.writeInt(payload.skin.BackManeColor);
                buf.writeInt(payload.skin.BackManeVariant);
                buf.writeInt(payload.skin.HoofVariant);
                buf.writeInt(payload.skin.HoofColor);
                buf.writeInt(payload.skin.WingsVariant);
                buf.writeInt(payload.skin.WingsColor);
                buf.writeInt(payload.skin.WingsColor2);
                buf.writeInt(payload.skin.HornVariant);
                buf.writeInt(payload.skin.HornColor);
                buf.writeInt(payload.skin.HornColor2);

                byte[] cutiemarkBytes = payload.skin.getCutiemarkBytes();
                buf.writeBoolean(cutiemarkBytes != null);
                if (cutiemarkBytes != null) {
                    buf.writeByteArray(cutiemarkBytes);
                }
            },
            buf -> {
                String uuid = buf.readUtf();
                int bodyColor = buf.readInt();
                int maneColor = buf.readInt();
                int maneColor2 = buf.readInt();
                int maneVariant = buf.readInt();
                int tailColor = buf.readInt();
                int tailVariant = buf.readInt();
                int eyeColor = buf.readInt();
                int eyeVariant = buf.readInt();
                int pupilColor = buf.readInt();
                int pupilVariant = buf.readInt();
                int bodyPatterns = buf.readInt();
                int bodyPatternsColors = buf.readInt();
                int backManeColor = buf.readInt();
                int backManeVariant = buf.readInt();
                int hoofVariant = buf.readInt();
                int hoofColor = buf.readInt();
                int wingsVariant = buf.readInt();
                int wingsColor = buf.readInt();
                int wingsColor2 = buf.readInt();
                int hornVariant = buf.readInt();
                int hornColor = buf.readInt();
                int hornColor2 = buf.readInt();

                PonySkin skin = new PonySkin(bodyColor, maneColor, maneColor2, tailColor, eyeColor, pupilColor, maneVariant, tailVariant, eyeVariant, pupilVariant, bodyPatterns, bodyPatternsColors, backManeVariant, backManeColor, hoofVariant, hoofColor, wingsVariant, wingsColor, wingsColor2, hornVariant, hornColor, hornColor2);
                byte[] cutiemarkBytes = null;
                if (buf.readBoolean()) {
                    cutiemarkBytes = buf.readByteArray(MAX_CUTIEMARK_BYTES);
                }
                skin.setCutiemarkBytes(cutiemarkBytes);
                return new PonySkinPayload(uuid, skin);
            }
    );

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}