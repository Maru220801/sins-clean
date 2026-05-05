package net.mcreator.sins.event;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingHealEvent;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsPlayerEvents {

    // ══════════════════════════════════════════════════════════════
    // HEALING RECEIVED (Medical Discipline)
    // ══════════════════════════════════════════════════════════════
    @SubscribeEvent
    public static void onPlayerHeal(LivingHealEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        int level = (int) vars.INDMedicalDiscipline;
        if (level <= 0) return;

        // Lv1=+5%, Lv2=+6%, Lv3=+7%, Lv4=+8%, Lv5=+9%
        double bonus = 0.04 + level * 0.01;
        event.setAmount(event.getAmount() * (float)(1.0 + bonus));
    }

    // ══════════════════════════════════════════════════════════════
    // INCOMING DAMAGE MODIFIERS
    // ══════════════════════════════════════════════════════════════
    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent.Pre event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        float damage = event.getNewDamage();

        // ── Healthy Guard: -% урона если HP > 80% ──
        int guardLevel = (int) vars.INDHealthyGuard;
        if (guardLevel > 0) {
            float maxHp = player.getMaxHealth();
            float currentHp = player.getHealth();
            if (currentHp / maxHp > 0.80f) {
                // Lv1=-3%, Lv2=-4%, Lv3=-5%, Lv4=-6%
                double reduction = 0.02 + guardLevel * 0.01;
                damage *= (float)(1.0 - reduction);
            }
        }

        // ── Anti-Crit Padding: -% крит-урона ──
        int critPadLevel = (int) vars.INDAntiCritPadding;
        if (critPadLevel > 0) {
            // Проверяем что урон от игрока/моба (не падение/огонь)
            var source = event.getSource();
            if (source.getEntity() != null) {
                // Lv1=-6%, Lv2=-8%, Lv3=-10%
                double reduction = 0.04 + critPadLevel * 0.02;
                damage *= (float)(1.0 - reduction);
            }
        }

        // ── Second Wind: при HP < 25% урон снижается ──
        int secondWindLevel = (int) vars.INDSecondWind;
        if (secondWindLevel > 0) {
            float maxHp = player.getMaxHealth();
            float currentHp = player.getHealth();
            if (currentHp / maxHp < 0.25f) {
                // Lv1=-8%, Lv2=-12%, Lv3=-16%
                double reduction = secondWindLevel * 0.04 + 0.04;
                damage *= (float)(1.0 - reduction);
            }
        }

        event.setNewDamage(damage);
    }
}