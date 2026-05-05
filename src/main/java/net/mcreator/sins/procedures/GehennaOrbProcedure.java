package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.GehennaOrbProjectileEntity;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GehennaOrbProcedure {
    private static final Logger LOGGER = LoggerFactory.getLogger("GehennaOrb");

    public static void execute(LevelAccessor world, Entity entity, double holdTicks) {
        if (world == null || entity == null) return;
        if (!(entity instanceof Player player)) return;
        if (!(world instanceof Level level)) return;
        if (level.isClientSide) return;

        Skill skill = SkillRegistry.getByStringId("gehenna_orb");
        if (skill == null) return;
        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0) return;

        if (holdTicks < 1) holdTicks = 1;

        LOGGER.info("=== GEHENNA ORB DEBUG ===");
        LOGGER.info("holdTicks={}, skillLevel={}", holdTicks, skillLevel);

        float baseCharge = Math.min(1.0f, (float) (holdTicks / 60.0));
        float overcharge = 0.0f;
        if (holdTicks > 60) {
            overcharge = Math.min(1.0f, (float)((holdTicks - 60) / 120.0));
        }

        float damageBase = 5.0f + skillLevel * 1.5f;
        float damageCharge = (10.0f + skillLevel * 3.0f) * baseCharge;
        float damageOvercharge = (5.0f + skillLevel * 2.0f) * overcharge;
        float damage = damageBase + damageCharge + damageOvercharge;

        float radiusBase = 1.5f + skillLevel * 0.2f;
        float radiusCharge = (2.5f + skillLevel * 0.5f) * baseCharge;
        float radiusOvercharge = (1.5f + skillLevel * 0.3f) * overcharge;
        float radius = radiusBase + radiusCharge + radiusOvercharge;

        int burnTicksBase = 30 + skillLevel * 10;
        int burnTicksCharge = (int) ((70 + skillLevel * 20) * baseCharge);
        int burnTicksOvercharge = (int) ((50 + skillLevel * 15) * overcharge);
        int burnTicks = burnTicksBase + burnTicksCharge + burnTicksOvercharge;

        int burnDamage = 1 + skillLevel;

        float scaleBase = 0.4f + skillLevel * 0.1f;
        float scaleCharge = (1.1f + skillLevel * 0.2f) * baseCharge;
        float scaleOvercharge = (0.8f + skillLevel * 0.2f) * overcharge;
        float visualScale = scaleBase + scaleCharge + scaleOvercharge;

        LOGGER.info("baseCharge={}, overcharge={}", baseCharge, overcharge);
        LOGGER.info("damage={}, radius={}, visualScale={}", damage, radius, visualScale);

        GehennaOrbProjectileEntity orb = new GehennaOrbProjectileEntity(
            level, player, damage, radius, burnTicks, burnDamage, visualScale
        );
        level.addFreshEntity(orb);
        
        LOGGER.info("Orb spawned with scale={}", visualScale);
    }
}