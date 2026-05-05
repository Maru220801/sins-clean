package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.HellfireBirdEntity;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.projectile.ProjectileUtil;

import java.util.UUID;

public class HellfireBirdProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null) return;
        if (!(entity instanceof Player player)) return;
        if (!(world instanceof Level level)) return;
        if (level.isClientSide) return;

        Skill skill = SkillRegistry.getByStringId("hellfire_bird");
        if (skill == null) return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0) return;

        float damage = 12.0f + (skillLevel * 4.0f);
        
        // Хитбокс взрыва: 3.5 блока на 1 лвл, 8 блоков на 10 лвл
        float explosionRadius = 1.0f + (skillLevel * 1.5f); 
        
        int burnTicks = 80 + (skillLevel * 20);
        int burnDamage = 2 + skillLevel;
        
        // Масштаб САМОЙ ПТИЦЫ (почти не растет)
        float birdScale = 1.0f + (skillLevel - 1) * 0.05f;

        // Ищем цель по Raycast
        UUID targetUUID = null;
        Vec3 startVec = player.getEyePosition();
        Vec3 endVec = startVec.add(player.getLookAngle().scale(30));
        
        HitResult hit = ProjectileUtil.getEntityHitResult(player, startVec, endVec, player.getBoundingBox().inflate(1.0D), e -> e instanceof LivingEntity && e.isAlive() && e != player, 30.0f * 30.0f);
        
        if (hit instanceof EntityHitResult entityHitResult) {
            targetUUID = entityHitResult.getEntity().getUUID();
        }

        HellfireBirdEntity bird = new HellfireBirdEntity(
            level, player, damage, explosionRadius, burnTicks, burnDamage, birdScale
        );
        
        bird.setTargetUUID(targetUUID);
        level.addFreshEntity(bird);
    }
}