package net.mcreator.sins.client;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.TentacleInputC2SPayload;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class AbyssTentacleClientInput {

    private static float lastForward = 0f;
    private static float lastStrafe = 0f;
    private static boolean lastJump = false;
    private static boolean lastSneak = false;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        var v = mc.player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (!v.AbyssTentaclesActive) return;

        float forward = mc.player.zza;
        float strafe = mc.player.xxa;
        boolean jump = mc.options.keyJump.isDown();
        boolean sneak = mc.options.keyShift.isDown();

        if (Math.abs(forward - lastForward) < 0.01f
            && Math.abs(strafe - lastStrafe) < 0.01f
            && jump == lastJump
            && sneak == lastSneak) {
            return;
        }

        lastForward = forward;
        lastStrafe = strafe;
        lastJump = jump;
        lastSneak = sneak;

        PacketDistributor.sendToServer(new TentacleInputC2SPayload(forward, strafe, jump, sneak));
    }
}