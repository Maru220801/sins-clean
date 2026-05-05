package net.mcreator.sins.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record FairyWeaponActionC2SPayload(String action) implements CustomPacketPayload {
    public static final Type<FairyWeaponActionC2SPayload> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath("sins", "fairy_weapon_action"));

    public static final StreamCodec<FriendlyByteBuf, FairyWeaponActionC2SPayload> CODEC =
        StreamCodec.of(
            (buf, msg) -> buf.writeUtf(msg.action, 64),
            buf -> new FairyWeaponActionC2SPayload(buf.readUtf(64))
        );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}