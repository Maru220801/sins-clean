package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Бочка отключена. Пакет оставлен no-op, чтобы не ломать сборку,
 * если где-то он ещё зарегистрирован/остался файл.
 *
 * Рекомендуется убрать регистрацию этого пакета из SinsNetworkRegistry.
 */
public record C2SBarrelRollPacket(boolean rollRight) implements CustomPacketPayload {

    public static final Type<C2SBarrelRollPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "barrel_roll"));

    public static final StreamCodec<FriendlyByteBuf, C2SBarrelRollPacket> STREAM_CODEC =
            StreamCodec.of(
                    (buf, msg) -> buf.writeBoolean(msg.rollRight),
                    buf -> new C2SBarrelRollPacket(buf.readBoolean())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(C2SBarrelRollPacket msg, IPayloadContext ctx) {
        // no-op: бочка отключена
        ctx.enqueueWork(() -> {});
    }
}