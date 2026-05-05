package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.neoforged.neoforge.network.handling.IPayloadHandler;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;

public record RMBClickC2SPayload(boolean press) implements CustomPacketPayload {

    public static final Type<RMBClickC2SPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "rmb_click"));

    public static final StreamCodec<RegistryFriendlyByteBuf, RMBClickC2SPayload> STREAM_CODEC =
            StreamCodec.of(
                    (RegistryFriendlyByteBuf buf, RMBClickC2SPayload msg) -> buf.writeBoolean(msg.press()),
                    (RegistryFriendlyByteBuf buf) -> new RMBClickC2SPayload(buf.readBoolean())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static final IPayloadHandler<RMBClickC2SPayload> HANDLER = (msg, ctx) -> {
        ctx.enqueueWork(() -> {
            var pl = ctx.player();
            if (!(pl instanceof ServerPlayer sp)) return;

            // Гард: обрабатываем только если в руке меч
            if (!sp.getMainHandItem().is(ItemTags.SWORDS)) return;

            if (msg.press()) {
                // Нажатие ПКМ — вызови свою процедуру
                net.mcreator.sins.procedures.RMBClickBattleSystemProcedure.execute(
                        sp.level(), sp.getX(), sp.getY(), sp.getZ(), sp
                );
            } else {
                // Отпускание ПКМ — вызови свою процедуру
                net.mcreator.sins.procedures.RMBReleaseBattleSystemProcedure.execute(
                        sp.level(), sp.getX(), sp.getY(), sp.getZ(), sp
                );
            }
        });
    };
}