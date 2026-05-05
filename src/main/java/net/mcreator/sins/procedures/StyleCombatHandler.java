package net.mcreator.sins.procedures;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;

import java.util.List;

@EventBusSubscriber
public class StyleCombatHandler {

    // ResourceLocation для модификаторов (NeoForge 1.21.1 формат)
    private static final ResourceLocation BLITZ_ID = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "blitz_attack_speed");
    private static final ResourceLocation SHADOW_STEP_ID = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "shadow_step_speed");
    private static final ResourceLocation ADRENALINE_ID = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "adrenaline_speed");

    // ===== Phase: неуязвимость во время дэша =====
    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        int dashTicks = player.getPersistentData().getInt("sins_dash_ticks");
        if (dashTicks > 0 && (int) vars.DashStyle == 1 && vars.INDPhase >= 1) {
            if (event instanceof ICancellableEvent c) c.setCanceled(true);
        }
    }

    // ===== Tick: Blitz/Impact/ShadowStep/Adrenaline timers =====
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return; // Только на сервере
        
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        // ---- уменьшение dash таймера ----
        int dashTicks = player.getPersistentData().getInt("sins_dash_ticks");
        if (dashTicks > 0) {
            player.getPersistentData().putInt("sins_dash_ticks", dashTicks - 1);
        }

        // ---- Blitz: +50% attack speed 2 sec ----
        int blitzTicks = player.getPersistentData().getInt("sins_blitz_ticks");
        if ((int) vars.DashStyle == 3 && vars.INDBlitz >= 1) {
            if (blitzTicks > 0) {
                ensureModifier(player, Attributes.ATTACK_SPEED, BLITZ_ID, 0.50);
                player.getPersistentData().putInt("sins_blitz_ticks", blitzTicks - 1);
            } else {
                removeModifier(player, Attributes.ATTACK_SPEED, BLITZ_ID);
            }
        } else {
            removeModifier(player, Attributes.ATTACK_SPEED, BLITZ_ID);
            player.getPersistentData().putInt("sins_blitz_ticks", 0);
        }

        // ---- Impact: удар при столкновении ----
        int impactTicks = player.getPersistentData().getInt("sins_impact_ticks");
        if ((int) vars.DashStyle == 2 && vars.INDImpact >= 1) {
            if (impactTicks > 0) {
                player.getPersistentData().putInt("sins_impact_ticks", impactTicks - 1);

                boolean didHit = player.getPersistentData().getBoolean("sins_impact_hit");
                if (!didHit) {
                    LivingEntity target = findImpactTarget(player, 1.6);
                    if (target != null) {
                        DamageSource ds = player.damageSources().playerAttack(player);
                        target.hurt(ds, 7.0f);

                        // сильный нокбэк
                        double dx = target.getX() - player.getX();
                        double dz = target.getZ() - player.getZ();
                        float kb = 2.2f;
                        target.knockback(kb, -dx, -dz);

                        player.getPersistentData().putBoolean("sins_impact_hit", true);
                    }
                }
            }
        } else {
            player.getPersistentData().putInt("sins_impact_ticks", 0);
            player.getPersistentData().putBoolean("sins_impact_hit", false);
        }

        // ---- Shadow Step timer: +30% move speed 2 sec ----
        int shadowTicks = player.getPersistentData().getInt("sins_shadow_step_ticks");
        if (shadowTicks > 0) {
            ensureModifier(player, Attributes.MOVEMENT_SPEED, SHADOW_STEP_ID, 0.30);
            player.getPersistentData().putInt("sins_shadow_step_ticks", shadowTicks - 1);
        } else {
            removeModifier(player, Attributes.MOVEMENT_SPEED, SHADOW_STEP_ID);
        }

        // ---- Adrenaline: HP < 30% => +20% speed ----
        if (vars.INDAdrenaline >= 1) {
            float hp = player.getHealth();
            float max = player.getMaxHealth();
            if (max > 0 && (hp / max) < 0.30f) {
                ensureModifier(player, Attributes.MOVEMENT_SPEED, ADRENALINE_ID, 0.20);
            } else {
                removeModifier(player, Attributes.MOVEMENT_SPEED, ADRENALINE_ID);
            }
        } else {
            removeModifier(player, Attributes.MOVEMENT_SPEED, ADRENALINE_ID);
        }
    }

    private static LivingEntity findImpactTarget(Player player, double radius) {
        List<LivingEntity> list = player.level().getEntitiesOfClass(
                LivingEntity.class,
                player.getBoundingBox().inflate(radius),
                e -> e != player && e.isAlive() && e.isPickable()
        );
        if (list.isEmpty()) return null;
        
        LivingEntity best = null;
        double bestDist = Double.MAX_VALUE;
        for (LivingEntity e : list) {
            double d = e.distanceToSqr(player);
            if (d < bestDist) {
                bestDist = d;
                best = e;
            }
        }
        return best;
    }

    /**
     * Добавляет модификатор если его ещё нет
     */
    private static void ensureModifier(Player player, Holder<Attribute> attribute, ResourceLocation id, double amount) {
        AttributeInstance inst = player.getAttribute(attribute);
        if (inst == null) return;
        
        if (inst.getModifier(id) == null) {
            inst.addTransientModifier(new AttributeModifier(
                id,
                amount,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            ));
        }
    }

    /**
     * Удаляет модификатор если он есть
     */
    private static void removeModifier(Player player, Holder<Attribute> attribute, ResourceLocation id) {
        AttributeInstance inst = player.getAttribute(attribute);
        if (inst == null) return;
        
        if (inst.getModifier(id) != null) {
            inst.removeModifier(id);
        }
    }
}