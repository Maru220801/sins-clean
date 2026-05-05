package net.mcreator.sins.procedures;

import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillHoldManager;
import net.mcreator.sins.skills.SkillRegistry;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

@EventBusSubscriber
public class HoldDamageCancelProcedure {

    @SubscribeEvent
    public static void onEntityDamage(LivingDamageEvent.Pre event) {
        LivingEntity entity = event.getEntity();
        
        if (!(entity instanceof Player player)) return;
        if (!SkillHoldManager.isHolding(player)) return;

        String skillId = SkillHoldManager.getHoldingSkillId(player);
        Skill skill = SkillRegistry.getByStringId(skillId);
        if (skill == null) return;

        if (skill.interruptOnDamage()) {
            float threshold = skill.getDamageCancelThreshold();
            
            if (threshold < 0) {
                SkillHoldManager.stopHold(player);
            } else {
                float maxHp = player.getMaxHealth();
                float damageAmount = event.getNewDamage();
                if (damageAmount >= (maxHp * threshold)) {
                    SkillHoldManager.stopHold(player);
                }
            }
        }
    }
}