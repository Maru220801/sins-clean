package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class HellfireCloakProcedure {

    private static final ResourceLocation FX_CLOAK_ACTIVATE = ResourceLocation.parse("photon:hellfire_cloak_activate");
    private static final ResourceLocation FX_CLOAK_AURA = ResourceLocation.parse("photon:hellfire_cloak_aura");

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null)
            return;
        if (!(entity instanceof Player player))
            return;
        if (!(world instanceof Level level))
            return;
        if (level.isClientSide)
            return;

        Skill skill = SkillRegistry.getByStringId("hellfire_cloak");
        if (skill == null)
            return;

        int skillLevel = skill.getLevel(player);
        if (skillLevel <= 0)
            return;

        int duration = 200 + (skillLevel * 40);
        float visualScale = 0.8f + (skillLevel * 0.2f);

        player.getPersistentData().putBoolean("HellfireCloakActive", true);
        player.getPersistentData().putInt("HellfireCloakTicks", duration);
        player.getPersistentData().putInt("HellfireCloakLevel", skillLevel);

        player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, duration, 0, false, false));

        sendEntityEffect(FX_CLOAK_ACTIVATE, player, new Vec3(0, 0, 0), new Vec3(visualScale, visualScale, visualScale), true);
        sendEntityEffect(FX_CLOAK_AURA, player, new Vec3(0, 0, 0), new Vec3(visualScale, visualScale, visualScale), false);
    }

    private static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale, boolean allowMulti) {
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(allowMulti);
        cmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(cmd);
    }
}