package net.mcreator.sins.util;

import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class SkillLevelUtil {
    public static int getLevel(Entity entity, String skillId, int fallback) {
        if (!(entity instanceof Player p)) return fallback;
        Skill s = SkillRegistry.getByStringId(skillId);
        if (s == null) return fallback;
        return s.getLevel(p);
    }
}