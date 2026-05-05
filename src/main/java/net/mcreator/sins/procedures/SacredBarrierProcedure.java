package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.SacredBarrierDomeEntity;
import net.mcreator.sins.init.SinsModEntities;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

public class SacredBarrierProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity == null || entity.level().isClientSide()) return;
        if (!(world instanceof ServerLevel serverLevel)) return;

        int level = getSkillLevel(entity, "sacred_barrier");
        double magicPower = entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower;

        removeOldBarrierProcedure(serverLevel, entity);

        SacredBarrierDomeEntity barrier = new SacredBarrierDomeEntity(SinsModEntities.SACRED_BARRIER_DOME.get(), serverLevel);
        barrier.setPos(entity.getX(), entity.getY(), entity.getZ());
        barrier.getPersistentData().putString("BarrierOwnerUUID", entity.getStringUUID());
        barrier.getPersistentData().putDouble("BarrierX", entity.getX());
        barrier.getPersistentData().putDouble("BarrierY", entity.getY());
        barrier.getPersistentData().putDouble("BarrierZ", entity.getZ());
        barrier.getPersistentData().putInt("BarrierLevel", level);

        // Более плотный барьер: радиус и жизнь растут от уровня и MagicPower.
        double radius = 5.0 + (level - 1.0) * 0.25 + magicPower * 0.01;
        int life = 500 + Math.min(200, level * 8 + (int) (magicPower * 0.2));
        // Щит барьера, в который перенаправляется входящий урон союзников внутри.
        double shieldHp = 120.0 + level * 35.0 + magicPower * 1.4;
        barrier.getPersistentData().putDouble("BarrierRadius", radius);
        barrier.getPersistentData().putInt("BarrierLife", life);
        barrier.getPersistentData().putDouble("BarrierShieldHP", shieldHp);
        barrier.getPersistentData().putDouble("BarrierShieldMaxHP", shieldHp);

        serverLevel.addFreshEntity(barrier);
        entity.getPersistentData().putBoolean("SacredBarrierHolding", true);
    }

    private static void removeOldBarrierProcedure(ServerLevel level, Entity owner) {
        String ownerUuid = owner.getStringUUID();

        for (SacredBarrierDomeEntity barrier : level.getEntitiesOfClass(SacredBarrierDomeEntity.class, owner.getBoundingBox().inflate(256))) {
            if (ownerUuid.equals(barrier.getPersistentData().getString("BarrierOwnerUUID"))) {
                barrier.discard();
            }
        }
    }

    private static int getSkillLevel(Entity entity, String skillId) {
        if (entity instanceof Player player) {
            Skill skill = SkillRegistry.getByStringId(skillId);
            if (skill != null) return skill.getLevel(player);
        }
        return 1;
    }
}