package net.mcreator.sins.client;

import net.mcreator.sins.network.SwordTrailSyncPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class SwordTrailSyncClientHandler {
    private SwordTrailSyncClientHandler() {}

    public static void handle(SwordTrailSyncPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null) return;
            Entity e = mc.level.getEntity(payload.entityId());
            if (e != null) {
                e.getPersistentData().putBoolean("SwordTrailActive", payload.active());
            }
        });
    }
}