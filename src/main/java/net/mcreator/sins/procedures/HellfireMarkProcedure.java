package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;
import java.util.UUID;

public class HellfireMarkProcedure {

    private static final String MARK_TAG = "HellfireMarkTarget";
    private static final ResourceLocation FX_MARK_APPLY = ResourceLocation.parse("photon:hellfire_mark_apply");
    private static final ResourceLocation FX_MARK_DETONATE = ResourceLocation.parse("photon:hellfire_mark_detonate");

    private static final float FX_APPLY_BASE = 0.5f;
    private static final float FX_DETONATE_BASE = 2.0f;

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null)
            return;
        if (!(entity instanceof Player player))
            return;
        if (!(world instanceof Level level))
            return;
        if (level.isClientSide)
            return;

        Skill skill = SkillRegistry.getByStringId("hellfire_mark");
        if (skill == null)
            return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0)
            return;

        String markedUUID = player.getPersistentData().getString(MARK_TAG);
        if (!markedUUID.isEmpty()) {
            activateMark(level, player, markedUUID, skillLevel);
            return;
        }

        Vec3 eyePos = player.getEyePosition();
        Vec3 lookVec = player.getLookAngle();

        LivingEntity target = null;
        double maxDist = 15.0 + (skillLevel * 5.0);

        for (double d = 1; d <= maxDist; d += 0.5) {
            Vec3 pos = eyePos.add(lookVec.scale(d));
            AABB hitbox = new AABB(pos.subtract(0.5, 0.5, 0.5), pos.add(0.5, 0.5, 0.5));

            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, hitbox,
                e -> e != player && e.isAlive());

            if (!targets.isEmpty()) {
                target = targets.get(0);
                break;
            }
        }

        if (target == null)
            return;

        player.getPersistentData().putString(MARK_TAG, target.getUUID().toString());
        target.getPersistentData().putBoolean("HellfireMarkOnMe", true);
        target.getPersistentData().putString("HellfireMarkOwner", player.getUUID().toString());

        sendEntityEffect(FX_MARK_APPLY, target, new Vec3(0, 1, 0), new Vec3(0.5, 0.5, 0.5));
    }

    private static void activateMark(Level level, Player caster, String targetUUID, int skillLevel) {
        UUID uuid;
        try {
            uuid = UUID.fromString(targetUUID);
        } catch (Exception e) {
            caster.getPersistentData().putString(MARK_TAG, "");
            return;
        }

        LivingEntity target = null;
        for (Entity e : level.getEntities(caster, caster.getBoundingBox().inflate(50))) {
            if (e.getUUID().equals(uuid) && e instanceof LivingEntity le) {
                target = le;
                break;
            }
        }

        caster.getPersistentData().putString(MARK_TAG, "");

        if (target == null || !target.isAlive())
            return;

        target.getPersistentData().putBoolean("HellfireMarkOnMe", false);

        float damage = 12.0f + (skillLevel * 8.0f);
        double launchPower = 0.5 + (skillLevel * 0.1);
        int burnTicks = 100 + (skillLevel * 50);
        int burnDamage = 2 + skillLevel;

        float detonateScale = 1.0f + (skillLevel * 0.5f);

        target.setDeltaMovement(target.getDeltaMovement().add(0, launchPower, 0));
        target.hurtMarked = true;

        target.hurt(level.damageSources().magic(), damage);
        HellfireEffectsManager.applyHellfireBurn(target, burnTicks, burnDamage);

        sendEntityEffect(FX_MARK_DETONATE, target, new Vec3(0, 1, 0), new Vec3(detonateScale, detonateScale, detonateScale));
    }

    private static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(cmd);
    }
}