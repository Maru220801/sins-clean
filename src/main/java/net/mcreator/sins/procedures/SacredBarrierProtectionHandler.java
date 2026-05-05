package net.mcreator.sins.procedures;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.entity.SacredBarrierDomeEntity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SacredBarrierProtectionHandler {
    private SacredBarrierProtectionHandler() {
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity target = event.getEntity();
        if (target == null || target.level().isClientSide()) return;

        SacredBarrierDomeEntity barrier = findProtectingBarrier(target);
        if (barrier == null) return;

        float amount = event.getAmount();
        event.setCanceled(true);

        // Перенаправляем урон в «щит» барьера.
        double hp = barrier.getPersistentData().getDouble("BarrierShieldHP");
        double redirected = Math.max(0.5, amount * 10.0);
        hp -= redirected;
        barrier.getPersistentData().putDouble("BarrierShieldHP", hp);

        if (hp <= 0.0) {
            barrier.discard();
        }
    }

    @SubscribeEvent
    public static void onLivingTick(EntityTickEvent.Pre event) {
        if (!(event.getEntity() instanceof LivingEntity target)) return;
        if (target.level().isClientSide()) return;

        SacredBarrierDomeEntity barrier = findProtectingBarrier(target);
        if (barrier == null) return;

        // Подчищаем периодические эффекты, даже если они накладываются отдельно от урона.
        target.clearFire();
        target.setRemainingFireTicks(0);
        target.removeEffect(MobEffects.POISON);
        target.removeEffect(MobEffects.WITHER);
        target.removeEffect(MobEffects.BLINDNESS);
        target.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
        target.removeEffect(MobEffects.WEAKNESS);
        target.removeEffect(MobEffects.DIG_SLOWDOWN);
        target.removeEffect(MobEffects.CONFUSION);
        target.removeEffect(MobEffects.HUNGER);
    }

    private static SacredBarrierDomeEntity findProtectingBarrier(LivingEntity target) {
        Vec3 pos = target.position();
        AABB search = new AABB(pos.x - 14, pos.y - 8, pos.z - 14, pos.x + 14, pos.y + 8, pos.z + 14);

        for (SacredBarrierDomeEntity barrier : target.level().getEntitiesOfClass(SacredBarrierDomeEntity.class, search)) {
            if (barrier == null || barrier.isRemoved()) continue;

            LivingEntity owner = findOwner(barrier);
            if (owner == null || !owner.isAlive()) continue;

            String ownerTeam = getTeamName(owner);
            String targetTeam = getTeamName(target);
            if (ownerTeam.isEmpty() || targetTeam.isEmpty() || !ownerTeam.equals(targetTeam)) continue;

            double bx = barrier.getPersistentData().getDouble("BarrierX");
            double by = barrier.getPersistentData().getDouble("BarrierY");
            double bz = barrier.getPersistentData().getDouble("BarrierZ");
            double radius = barrier.getPersistentData().contains("BarrierRadius")
                ? barrier.getPersistentData().getDouble("BarrierRadius")
                : 5.0;

            Vec3 flat = new Vec3(target.getX() - bx, 0, target.getZ() - bz);
            boolean insideHorizontal = flat.length() <= (radius + 0.2);
            boolean insideVertical = target.getY() >= by - 3.0 && target.getY() <= by + 5.0;
            if (insideHorizontal && insideVertical) {
                return barrier;
            }
        }

        return null;
    }

    private static LivingEntity findOwner(SacredBarrierDomeEntity barrier) {
        String uuid = barrier.getPersistentData().getString("BarrierOwnerUUID");
        if (uuid == null || uuid.isEmpty()) return null;

        for (LivingEntity living : barrier.level().getEntitiesOfClass(LivingEntity.class, barrier.getBoundingBox().inflate(256))) {
            if (living.getStringUUID().equals(uuid)) return living;
        }
        return null;
    }

    private static String getTeamName(LivingEntity entity) {
        var team = entity.level().getScoreboard().getPlayersTeam(
            entity instanceof Player p ? p.getGameProfile().getName() : entity.getStringUUID()
        );
        return team != null ? team.getName() : "";
    }
}