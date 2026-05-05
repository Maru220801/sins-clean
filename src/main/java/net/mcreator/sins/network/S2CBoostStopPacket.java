package net.mcreator.sins.network;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.client.FlightAnimationState;
import net.mcreator.sins.PehkuiHitbox;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record S2CBoostStopPacket() implements CustomPacketPayload {

    public static final Type<S2CBoostStopPacket> TYPE = 
        new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "boost_stop"));

    public static final StreamCodec<FriendlyByteBuf, S2CBoostStopPacket> STREAM_CODEC = 
        StreamCodec.unit(new S2CBoostStopPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(S2CBoostStopPacket packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            LocalPlayer player = mc.player;
            if (player == null) return;
            
            // Сбрасываем состояние буста
            FlightState.setClientBoosting(false);
            
            // Сбрасываем анимацию
            FlightAnimationState.reset();
            
            // Сбрасываем хитбокс
            PehkuiHitbox.setBoostHitbox(player, false);
            
            // ВАЖНО: Принудительно сбрасываем скорость на клиенте
            player.setDeltaMovement(Vec3.ZERO);
            
            // Сбрасываем скорость полёта до базовой
            player.getAbilities().setFlyingSpeed(0.05f);
        });
    }
}