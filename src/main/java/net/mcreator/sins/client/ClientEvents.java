package net.mcreator.sins.client;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.PehkuiHitbox;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.C2SBoostPacket;
import net.mcreator.sins.network.C2SDoubleJumpPacket;
import net.mcreator.sins.network.C2SFlyTogglePacket;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class ClientEvents {

    private static boolean lastBoostSent = false;

    // ══════════════════════════════════════════════════════════════
    // DOUBLE JUMP
    // ══════════════════════════════════════════════════════════════
    private static boolean doubleJumpUsed = false;
    private static boolean wasJumpPressed = false;
    private static boolean wasOnGround = true;
    private static int airTime = 0;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        LocalPlayer player = mc.player;

        // ── R — переключение полёта ──
        while (KeyBindings.FLY_KEY.consumeClick()) {
            PacketDistributor.sendToServer(new C2SFlyTogglePacket());
        }

        // ── Double Jump ──
        handleDoubleJump(mc, player);

        // ── Ctrl (Sprint) — отправка состояния буста на сервер ──
        if (FlightState.isClientFlying()) {
            boolean sprintHeld = mc.options.keySprint.isDown();

            // Отправляем изменение состояния на сервер
            if (sprintHeld != lastBoostSent) {
                lastBoostSent = sprintHeld;
                FlightState.setClientBoosting(sprintHeld);
                PehkuiHitbox.setBoostHitbox(player, sprintHeld);
                PacketDistributor.sendToServer(new C2SBoostPacket(sprintHeld));
            }

            // Анимации
            boolean forward = mc.options.keyUp.isDown();
            boolean left = mc.options.keyLeft.isDown();
            boolean right = mc.options.keyRight.isDown();

            if (FlightState.isClientBoosting()) {
                FlightAnimationState.tick(player, true, false, left, right);
            } else {
                FlightAnimationState.tick(player, false, true, left, right);
            }
        } else {
            // Сброс при выключении полёта
            if (lastBoostSent) {
                lastBoostSent = false;
                FlightState.setClientBoosting(false);
                PehkuiHitbox.setBoostHitbox(player, false);
                PacketDistributor.sendToServer(new C2SBoostPacket(false));
            }

            FlightAnimationState.tick(player, false, false, false, false);
        }
    }

    // ══════════════════════════════════════════════════════════════
    // DOUBLE JUMP HANDLER
    // ══════════════════════════════════════════════════════════════
    private static void handleDoubleJump(Minecraft mc, LocalPlayer player) {
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        int doubleJumpLevel = (int) vars.INDDoubleJump;

        if (doubleJumpLevel <= 0) {
            doubleJumpUsed = false;
            wasJumpPressed = mc.options.keyJump.isDown();
            wasOnGround = player.onGround();
            airTime = 0;
            return;
        }

        boolean onGround = player.onGround();

        // Сброс при касании земли
        if (onGround) {
            doubleJumpUsed = false;
            airTime = 0;
            wasJumpPressed = mc.options.keyJump.isDown();
            wasOnGround = true;
            return;
        }

        // Сброс в воде/лаве/полёте
        if (player.isInWater() || player.isInLava()
                || player.getAbilities().flying || FlightState.isClientFlying()) {
            doubleJumpUsed = false;
            airTime = 0;
            wasJumpPressed = mc.options.keyJump.isDown();
            wasOnGround = onGround;
            return;
        }

        // Считаем время в воздухе
        airTime++;

        boolean jumpPressed = mc.options.keyJump.isDown();
        boolean jumpJustPressed = jumpPressed && !wasJumpPressed;

        // Игрок ТОЛЬКО ЧТО оторвался от земли - это обычный прыжок, пропускаем
        boolean justLeftGround = wasOnGround && !onGround;

        // Условия для двойного прыжка
        if (jumpJustPressed && !justLeftGround && airTime >= 3 && !doubleJumpUsed) {
            // Локальный прыжок для мгновенной отзывчивости
            player.setDeltaMovement(
                    player.getDeltaMovement().x,
                    0.5,
                    player.getDeltaMovement().z
            );
            player.fallDistance = 0f;

            // Отправляем на сервер для синхронизации
            PacketDistributor.sendToServer(new C2SDoubleJumpPacket());

            doubleJumpUsed = true;
        }

        wasJumpPressed = jumpPressed;
        wasOnGround = onGround;
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        FlightState.resetClient();
        FlightAnimationState.reset();

        doubleJumpUsed = false;
        wasJumpPressed = false;
        wasOnGround = true;
        airTime = 0;

        lastBoostSent = false;
    }
}