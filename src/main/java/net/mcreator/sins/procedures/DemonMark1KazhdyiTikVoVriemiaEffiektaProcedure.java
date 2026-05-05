package net.mcreator.sins.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModItems;

public class DemonMark1KazhdyiTikVoVriemiaEffiektaProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		AttributeModifier moddmspeedmov = null;
		AttributeModifier moddmspeedattack = null;
		AttributeModifier moddmhp = null;
		AttributeModifier moddmattackdamage = null;
		moddmspeedmov = new AttributeModifier(ResourceLocation.parse(("sins:" + "moddmspeedmov").toLowerCase(java.util.Locale.ENGLISH)),
				(double) (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower * 0.0001 * entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage), AttributeModifier.Operation.ADD_VALUE);
		moddmhp = new AttributeModifier(ResourceLocation.parse(("sins:" + "moddmhp").toLowerCase(java.util.Locale.ENGLISH)),
				(double) (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower * 0.1 * entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage), AttributeModifier.Operation.ADD_VALUE);
		moddmspeedattack = new AttributeModifier(ResourceLocation.parse(("sins:" + "moddmspeedattack").toLowerCase(java.util.Locale.ENGLISH)),
				(double) (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower * 0.001 * entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage), AttributeModifier.Operation.ADD_VALUE);
		moddmattackdamage = new AttributeModifier(ResourceLocation.parse(("sins:" + "moddmattackdamage").toLowerCase(java.util.Locale.ENGLISH)),
				(double) (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower * 0.02 * entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage), AttributeModifier.Operation.ADD_VALUE);
		entity.getPersistentData().putDouble("DemonMarkTick", (entity.getPersistentData().getDouble("DemonMarkTick") + 1));
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).mentalstate > entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower + 20) {
			entity.getPersistentData().putDouble("DemonMarkTickMax",
					((((entity.getData(SinsModVariables.PLAYER_VARIABLES).mentalstate - entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower) * 20) / 10) / entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage));
		} else {
			entity.getPersistentData().putDouble("DemonMarkTickMax", ((20d / 10) / entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage));
		}
		if (entity.getPersistentData().getDouble("DemonMarkTick") >= entity.getPersistentData().getDouble("DemonMarkTickMax")) {
			entity.getPersistentData().putDouble("DemonMarkTick", 0);
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.mentalstate = entity.getData(SinsModVariables.PLAYER_VARIABLES).mentalstate - 1;
				_vars.markSyncDirty();
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).mentalstate - 1 == 70) {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal((entity.getDisplayName().getString() + ": Control your power please")), true);
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).mentalstate - 1 == 40) {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal((entity.getDisplayName().getString() + ": You risk losing control, pull yourself together")), true);
			}
		}
		if (entity.getPersistentData().getBoolean("dmuppower") == true) {
			if (!entity.isShiftKeyDown()) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower + 0.5 <= Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage * 100) + 100) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.DemonMarkPickPower = entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower + 0.5;
						_vars.markSyncDirty();
					}
				}
			} else {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower - 0.5 > 0) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.DemonMarkPickPower = entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower - 0.5;
						_vars.markSyncDirty();
					}
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DmStage >= 1) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower > 100) {
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMark == 1) {
						if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == SinsModItems.DMS_1_V_1_HELMET.get()) {
							if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower > 200) {
								if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMark == 1) {
									if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == SinsModItems.DMS_2_V_1_HELMET.get()) {
										if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower > 300) {
											if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMark == 1) {
												if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == SinsModItems.DMS_3_V_1_HELMET.get()) {
													if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower > 400) {
														if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMark == 1) {
															if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == SinsModItems.DMS_4_V_1_HELMET.get()) {
																((LivingEntity) entity).getAttribute(Attributes.ATTACK_DAMAGE).removeModifier(moddmattackdamage.id());
															}
														}
													}
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
			((LivingEntity) entity).getAttribute(Attributes.ATTACK_DAMAGE).removeModifier(moddmattackdamage.id());
			((LivingEntity) entity).getAttribute(Attributes.MAX_HEALTH).removeModifier(moddmhp.id());
			((LivingEntity) entity).getAttribute(Attributes.ATTACK_SPEED).removeModifier(moddmspeedattack.id());
			((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(moddmspeedmov.id());
			if (!(((LivingEntity) entity).getAttribute(Attributes.MAX_HEALTH).getModifier(ResourceLocation.parse(("sins:" + "moddmhp").toLowerCase(java.util.Locale.ENGLISH))) != null)) {
				((LivingEntity) entity).getAttribute(Attributes.ATTACK_DAMAGE).addTransientModifier(moddmattackdamage);
				((LivingEntity) entity).getAttribute(Attributes.MAX_HEALTH).addTransientModifier(moddmhp);
				((LivingEntity) entity).getAttribute(Attributes.ATTACK_SPEED).addTransientModifier(moddmspeedattack);
				((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).addTransientModifier(moddmspeedmov);
			}
		}
	}
}