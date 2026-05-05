package net.mcreator.sins.client;

import net.mcreator.sins.network.FlightTrailSyncPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class FlightTrailSyncClientHandler {
    private FlightTrailSyncClientHandler() {}

    public static void handle(FlightTrailSyncPayload msg, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null) return;

            Entity target = mc.level.getEntity(msg.entityId());
            if (target != null) {
                target.getPersistentData().putBoolean("FlightTrailActive", msg.active());
            }
        });
    }
}