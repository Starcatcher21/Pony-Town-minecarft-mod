package com.github.starcatcher21.ponytown.payloads;

import com.github.starcatcher21.ponytown.PonySkin;
import com.github.starcatcher21.ponytown.PonyTown;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record PonySkinPayload(String playerUuid, PonySkin skin) implements CustomPacketPayload {
    public static final Type<PonySkinPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(PonyTown.MOD_ID, "skin_update"));

    public static final StreamCodec<FriendlyByteBuf, PonySkinPayload> CODEC = StreamCodec.of(
            (buf, payload) -> {
                buf.writeUtf(payload.playerUuid);
                buf.writeInt(payload.skin.BodyColor);
                buf.writeInt(payload.skin.ManeColor);
                buf.writeInt(payload.skin.ManeVariant);
                buf.writeInt(payload.skin.TailColor);
                buf.writeInt(payload.skin.TailVariant);
                buf.writeInt(payload.skin.EyeColor);
                buf.writeInt(payload.skin.EyeVariant);
                buf.writeInt(payload.skin.PupilColor);
                buf.writeInt(payload.skin.PupilVariant);
                buf.writeInt(payload.skin.BodyPatterns);
                buf.writeInt(payload.skin.BodyPatternsColors);
            },
            buf -> {
                String uuid = buf.readUtf();
                int bodyColor = buf.readInt();
                int maneColor = buf.readInt();
                int maneVariant = buf.readInt();
                int tailColor = buf.readInt();
                int tailVariant = buf.readInt();
                int eyeColor = buf.readInt();
                int eyeVariant = buf.readInt();
                int pupilColor = buf.readInt();
                int pupilVariant = buf.readInt();
                int bodyPatterns = buf.readInt();
                int bodyPatternsColors = buf.readInt();
                PonySkin skin = new PonySkin(bodyColor, maneColor, tailColor, eyeColor, pupilColor, maneVariant, tailVariant, eyeVariant, pupilVariant, bodyPatterns, bodyPatternsColors);
                return new PonySkinPayload(uuid, skin);
            }
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}