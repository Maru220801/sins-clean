package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

public class SunStrikePriStolknovieniiIghrokaSSushchnostiuProcedure {
	public static void execute(LevelAccessor world, Entity entity, Entity immediatesourceentity) {
		if (entity == null || immediatesourceentity == null)
			return;
		double FairyTick = 0;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_STRIKE_HIT_PER_TICK, 60, 1));
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(SinsModMobEffects.CHECK_SUN_HIT, 120, 1));
		if (entity instanceof LivingEntity _entity)
			_entity.setHealth((float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) - ScaleTypes.BASE.getScaleData(immediatesourceentity).getTargetScale()));
		entity.igniteForSeconds(15);
		SinsMod.queueServerWork(60, () -> {
			if (!immediatesourceentity.level().isClientSide())
				immediatesourceentity.discard();
		});
		SinsMod.queueServerWork(58, () -> {
			{
				Entity _ent = immediatesourceentity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "photon fx photon:sunstrikebeam entity @s 0 0 0 0 0 0 0 false false");
				}
			}
			SunStrikeKoghdaSnariadPopadaietVIghrokaProcedure.execute(world, entity, immediatesourceentity);
		});
	}
}