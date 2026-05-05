package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.SkillHoldManager;
import net.mcreator.sins.entity.ApocalypseMeteorEntity;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

public class ApocalypseProcedure {
    public static void execute(LevelAccessor world, Entity entity, double holdTicks) {
        if (world == null || entity == null) return;
        if (!(entity instanceof Player player)) return;
        if (!(world instanceof Level level)) return;
        if (level.isClientSide) return;

        Skill skill = SkillRegistry.getByStringId("apocalypse");
        if (skill == null) return;
        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0) return;

        int ticks = (int) holdTicks;
        boolean isOvercharged = ticks >= 200; // 10 секунд = 200 тиков

        // До оверчарджа: 1 метеорит каждые 2 тиков. После: каждые 1 тиков (3 в секунду)
        int interval = isOvercharged ? 1 : 2;
        if (ticks % interval != 0) return;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (vars.Minmana < 50) { SkillHoldManager.stopHold(player); return; }
        vars.Minmana -= 50;
        player.setData(SinsModVariables.PLAYER_VARIABLES, vars);

        Vec3 centerPos = player.position();
        
        // До оверчарджа: 50% мощности. После: 100%
        float powerMult = isOvercharged ? 1.0f : 0.5f;
        
        float radius = (10.0f + (skillLevel * 5.0f)) * powerMult; 
        float damage = (10.0f + (skillLevel * 5.0f)) * powerMult;
        int burnTicks = (int) ((100 + (skillLevel * 20)) * powerMult);
        int burnDamage = 2 + skillLevel;

        double offsetX = (level.random.nextDouble() - 0.5) * 2 * radius;
        double offsetZ = (level.random.nextDouble() - 0.5) * 2 * radius;
        double meteorX = centerPos.x + offsetX;
        double meteorZ = centerPos.z + offsetZ;
        
        int groundY = level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, BlockPos.containing(meteorX, 0, meteorZ)).getY();
        double meteorY = groundY + 30;

        ApocalypseMeteorEntity meteor = new ApocalypseMeteorEntity(level, player, damage, 2.5f + skillLevel * 0.5f, burnTicks, burnDamage, 2.0f + skillLevel * 0.5f);
        meteor.setPos(meteorX, meteorY, meteorZ);
        level.addFreshEntity(meteor);
    }
}