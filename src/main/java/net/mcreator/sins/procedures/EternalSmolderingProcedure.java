package net.mcreator.sins.procedures;

import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class EternalSmolderingProcedure {

    private static final ResourceLocation FX_BEAM = ResourceLocation.parse("photon:eternal_smolder_beam");
    private static final ResourceLocation FX_WOUND = ResourceLocation.parse("photon:eternal_smolder_wound");

    public static void execute(LevelAccessor world, Entity entity) {
        if (!(entity instanceof Player player)) return;
        if (!(world instanceof Level level)) return;
        if (level.isClientSide) return;

        Skill skill = SkillRegistry.getByStringId("eternal_smoldering");
        if (skill == null) return;
        int lvl = skill.getLevel(player);
        if (lvl <= 0) return;

        Vec3 eyePos = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        double range = 20.0 + (lvl * 2.0);
        Vec3 endPos = eyePos.add(look.scale(range));

        AABB rayBox = new AABB(eyePos, endPos).inflate(0.5);
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, rayBox, e -> e != player);

        LivingEntity closest = null;
        double closestDist = range;
        for (LivingEntity target : targets) {
            Vec3 toTarget = target.position().add(0, target.getEyeHeight() / 2, 0).subtract(eyePos);
            double dot = toTarget.normalize().dot(look);
            if (dot > 0.95) {
                double dist = toTarget.length();
                if (dist < closestDist) {
                    closestDist = dist;
                    closest = target;
                }
            }
        }

        sendEntityEffect(FX_BEAM, player, new Vec3(0, 0.5, 0), new Vec3(1, 1, (float) range));

        if (closest != null) {
            int infectionTicks = 200 + (lvl * 100);
            PurpleFlameEffectsManager.applyPurpleInfection(closest, infectionTicks, 1 + lvl);
            sendEntityEffect(FX_WOUND, closest, new Vec3(0, 1, 0), new Vec3(1, 1, 1));
        }
    }

    private static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale) {
        if (!(target.level() instanceof ServerLevel)) return;
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setScale(scale);
        PacketDistributor.sendToAllPlayers(cmd);
    }
}