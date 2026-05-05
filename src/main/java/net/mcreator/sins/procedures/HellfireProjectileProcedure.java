package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.HellfireEntity;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class HellfireProjectileProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null)
            return;
        if (!(entity instanceof Player player))
            return;
        if (!(world instanceof Level level))
            return;
        if (level.isClientSide)
            return;

        Skill skill = SkillRegistry.getByStringId("hellfire_projectile");
        if (skill == null)
            return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0)
            return;

        float damage = 6.0f + (skillLevel * 2.0f);
        int burnTicks = 60 + (skillLevel * 20);
        int burnDamage = 1 + skillLevel;
        float visualScale = 0.8f + (skillLevel * 0.2f);

        HellfireEntity projectile = new HellfireEntity(level, player, damage, burnTicks, burnDamage, visualScale);
        level.addFreshEntity(projectile);
    }
}