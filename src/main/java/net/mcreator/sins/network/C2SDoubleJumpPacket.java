package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record C2SDoubleJumpPacket() implements CustomPacketPayload {

    public static final Type<C2SDoubleJumpPacket> TYPE = 
        new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "double_jump"));

    public static final StreamCodec<FriendlyByteBuf, C2SDoubleJumpPacket> STREAM_CODEC = 
        StreamCodec.unit(new C2SDoubleJumpPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(C2SDoubleJumpPacket packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            if (ctx.player() instanceof ServerPlayer player) {
                var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
                int doubleJumpLevel = (int) vars.INDDoubleJump;
                
                // Серверная валидация
                if (doubleJumpLevel > 0 
                        && !player.onGround() 
                        && !player.isInWater() 
                        && !player.isInLava()
                        && !player.getAbilities().flying) {
                    
                    // Применяем прыжок НА СЕРВЕРЕ
                    player.setDeltaMovement(
                        player.getDeltaMovement().x,
                        0.5,
                        player.getDeltaMovement().z
                    );
                    player.fallDistance = 0f;
                    player.hurtMarked = true; // Синхронизация с клиентом
                }
            }
        });
    }
}