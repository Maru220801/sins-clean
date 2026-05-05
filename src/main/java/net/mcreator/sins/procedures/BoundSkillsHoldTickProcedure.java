package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillHoldManager;
import net.mcreator.sins.skills.SkillRegistry;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import javax.annotation.Nullable;

@EventBusSubscriber
public class BoundSkillsHoldTickProcedure {

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Pre event) {
        if (event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getEntity());
        }
    }

    public static void execute(LevelAccessor world, Entity entity) {
        execute(null, world, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
        if (entity == null) return;
        if (!(entity instanceof Player player)) return;

        SkillHoldManager.tickHold(entity);

        if (SkillHoldManager.isHolding(entity)) {
            String skillId = SkillHoldManager.getHoldingSkillId(entity);
            Skill skill = SkillRegistry.getByStringId(skillId);
            if (skill != null && skill.getHoldSpeedModifier() > 0.0f) {
                float mult = 1.0f - skill.getHoldSpeedModifier();
                Vec3 motion = entity.getDeltaMovement();
                entity.setDeltaMovement(new Vec3(motion.x * mult, motion.y, motion.z * mult));
            }
        }

        // КД тикает только на сервере, только для игроков, только 1 раз в тик
        if (!world.isClientSide()) {
            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
            Skill.SkillCooldownData.tickAllCooldowns(vars);
            player.setData(SinsModVariables.PLAYER_VARIABLES, vars);
        }

        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot1) { HoldBoundSkillProcedure.execute(world, entity, 1); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot2) { HoldBoundSkillProcedure.execute(world, entity, 2); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot3) { HoldBoundSkillProcedure.execute(world, entity, 3); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot4) { HoldBoundSkillProcedure.execute(world, entity, 4); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot5) { HoldBoundSkillProcedure.execute(world, entity, 5); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot6) { HoldBoundSkillProcedure.execute(world, entity, 6); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot7) { HoldBoundSkillProcedure.execute(world, entity, 7); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot8) { HoldBoundSkillProcedure.execute(world, entity, 8); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot9) { HoldBoundSkillProcedure.execute(world, entity, 9); }
        if (player.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot10) { HoldBoundSkillProcedure.execute(world, entity, 10); }
    }
}