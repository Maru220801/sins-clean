package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class DemonSlashKazhdyiTikPriPoliotieSnariadaProcedure {
	public static void execute(Entity entity, Entity immediatesourceentity) {
		if (entity == null || immediatesourceentity == null)
			return;
		immediatesourceentity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3((immediatesourceentity.getX() + immediatesourceentity.getPersistentData().getDouble("xrotdemonslash") * 2),
				(immediatesourceentity.getY() + immediatesourceentity.getPersistentData().getDouble("yrotdemonslash") * 2), (immediatesourceentity.getZ() + immediatesourceentity.getPersistentData().getDouble("zrotdemonslash") * 2)));
		if (!(entity == null)) {
			if (immediatesourceentity.getPersistentData().getBoolean("Hookrot") == false) {
				immediatesourceentity.getPersistentData().putDouble("xrotdemonslash", (entity.getLookAngle().x));
				immediatesourceentity.getPersistentData().putDouble("yrotdemonslash", (entity.getLookAngle().y));
				immediatesourceentity.getPersistentData().putDouble("zrotdemonslash", (entity.getLookAngle().z));
				immediatesourceentity.getPersistentData().putBoolean("Hookrot", true);
				{
					Entity _ent = immediatesourceentity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:demonslash entity @s 0 0 0 0 0 0 1 1 1 0 true true look");
					}
				}
			}
			if (immediatesourceentity.getPersistentData().getDouble("tickdeathdemonflame") >= 80) {
				if (!immediatesourceentity.level().isClientSide())
					immediatesourceentity.discard();
			}
			immediatesourceentity.getPersistentData().putDouble("tickdeathdemonflame", (immediatesourceentity.getPersistentData().getDouble("tickdeathdemonflame") + 1));
		}
	}
}