package net.mcreator.sins.procedures;

import com.lowdragmc.photon.command.BlockEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public class AshGroundProcedure {

    private static final ResourceLocation FX_ASH_GROUND = ResourceLocation.parse("photon:ash_ground");

    private static final float FX_ASH_BASE = 5.0f;

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null)
            return;
        if (!(entity instanceof Player player))
            return;
        if (!(world instanceof Level level))
            return;
        if (level.isClientSide)
            return;

        Skill skill = SkillRegistry.getByStringId("ash_ground");
        if (skill == null)
            return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0)
            return;

        double radius = 5.0 + (skillLevel * 2.0);
        int duration = 200 + (skillLevel * 100);
        float damage = 3.0f + (skillLevel * 1.5f);
        int burnDamage = 1 + skillLevel;

        Vec3 center = player.position();
        BlockPos centerBlock = player.blockPosition();

        player.getPersistentData().putBoolean("AshGroundActive", true);
        player.getPersistentData().putInt("AshGroundTicks", duration);
        player.getPersistentData().putDouble("AshGroundRadius", radius);
        player.getPersistentData().putDouble("AshGroundX", center.x);
        player.getPersistentData().putDouble("AshGroundY", center.y);
        player.getPersistentData().putDouble("AshGroundZ", center.z);
        player.getPersistentData().putFloat("AshGroundDamage", damage);
        player.getPersistentData().putInt("AshGroundBurnDamage", burnDamage);
        player.getPersistentData().putInt("AshGroundCenterX", centerBlock.getX());
        player.getPersistentData().putInt("AshGroundCenterY", centerBlock.getY());
        player.getPersistentData().putInt("AshGroundCenterZ", centerBlock.getZ());

        float ashScale = (float) (radius / FX_ASH_BASE);
        player.getPersistentData().putFloat("AshGroundScale", ashScale);

	sendBlockEffect(level, FX_ASH_GROUND, centerBlock, Vec3.ZERO, new Vec3(ashScale, ashScale, ashScale));
    }

    private static void sendBlockEffect(Level level, ResourceLocation fx, BlockPos pos, Vec3 offset, Vec3 scale) {
        if (!(level instanceof ServerLevel serverLevel))
            return;

        BlockEffectCommand cmd = new BlockEffectCommand();
        cmd.setLocation(fx);
        cmd.setPos(pos);
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setCheckState(false);
        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), cmd);
    }
}