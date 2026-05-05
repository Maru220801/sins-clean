package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.neoforged.neoforge.network.handling.IPayloadHandler;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

public record UpgradeSkillC2SPayload(String skillId) implements CustomPacketPayload {

	public static final Type<UpgradeSkillC2SPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "upgrade_skill"));

	public static final StreamCodec<FriendlyByteBuf, UpgradeSkillC2SPayload> STREAM_CODEC =
			StreamCodec.of(
					(buf, msg) -> buf.writeUtf(msg.skillId()),
					buf -> new UpgradeSkillC2SPayload(buf.readUtf(64))
			);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private static double clamp(double v, double min, double max) {
		return Math.max(min, Math.min(max, v));
	}

	private static double calcMaxFlightEnergy(SinsModVariables.PlayerVariables vars) {
		double lvl = vars.INDSustainedBoost;
		double max = 100.0 + lvl * 29.0;
		return clamp(max, 100.0, 3000.0);
	}

	public static final IPayloadHandler<UpgradeSkillC2SPayload> HANDLER = (msg, ctx) -> {
		ctx.enqueueWork(() -> {
			if (!(ctx.player() instanceof ServerPlayer sp)) return;

			var vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);

			// ===== NEW REGISTRY-BASED UPGRADE =====
			Skill regSkill = SkillRegistry.getByStringId(msg.skillId());
			if (regSkill != null) {
				if (!regSkill.canUpgrade(sp)) {
					sp.displayClientMessage(Component.literal("§cCannot upgrade this skill right now."), true);
					return;
				}
				int current = regSkill.getLevel(sp);
				regSkill.setLevel(sp, current + 1);
				vars.SkillPoint -= regSkill.upgradeCost();
				vars.markSyncDirty();

				sp.displayClientMessage(Component.literal(
						"§a" + regSkill.name() + " upgraded to Lv." + (current + 1) + " §7(-" + regSkill.upgradeCost() + " SP)"
				), false);
				return;
			}

			// ===== LEGACY SWITCH =====
			boolean isGiant = vars.Giant == 1;

			switch (msg.skillId()) {

				case "health" -> {
					int currentLevel = (int) (vars.Health / 2);
					int cost;
					if (currentLevel < 50) cost = 1;
					else if (currentLevel < 100) cost = 2;
					else if (currentLevel < 200) cost = 3;
					else cost = 5;

					if (vars.SkillPoint < cost) {
						sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true);
						return;
					}

					vars.Health += 2;
					vars.SkillPoint -= cost;
					vars.markSyncDirty();

					if (sp.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
						sp.getAttribute(Attributes.MAX_HEALTH).setBaseValue(20 + vars.Health);
					}

					sp.displayClientMessage(
							Component.literal("§cHealth upgraded! §7(-" + cost + " SP) §c+" + (int) vars.Health + " HP"), false);
				}

				case "move_speed" -> {
					int cost = 2;
					int maxLevel = isGiant ? 50 : 100;
					double increment = isGiant ? 0.002 : 0.001;

					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.IndSpeed >= maxLevel) { sp.displayClientMessage(Component.literal("§cMovement Speed is maxed out!"), true); return; }

					vars.IndSpeed += 1;
					vars.Speed += increment;
					vars.SkillPoint -= cost;
					vars.markSyncDirty();

					if (sp.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
						sp.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.1 + vars.Speed);
					}
					int percent = (int) (vars.Speed * 100 / 0.1);
					sp.displayClientMessage(Component.literal("§aSpeed upgraded! §7(-" + cost + " SP) §a+" + percent + "%"), false);
				}

				case "strength" -> {
					int cost = 1;
					int maxLevel = isGiant ? 150 : 100;

					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDStrenge >= maxLevel) { sp.displayClientMessage(Component.literal("§cStrength is maxed out!"), true); return; }

					vars.INDStrenge += 1;
					vars.Strength += 1;
					vars.SkillPoint -= cost;
					vars.markSyncDirty();

					if (sp.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
						sp.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(1.0 + vars.Strength);
					}
					sp.displayClientMessage(Component.literal("§6Strength upgraded! §7(-" + cost + " SP) §6+" + (int) vars.Strength + " ATK"), false);
				}

				case "defense" -> {
					int cost = 1;
					int maxLevel = isGiant ? 120 : 80;

					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDresist >= maxLevel) { sp.displayClientMessage(Component.literal("§cDefense is maxed out!"), true); return; }

					vars.INDresist += 1;
					vars.Resistans += 0.025;
					vars.SkillPoint -= cost;
					vars.markSyncDirty();

					ScaleTypes.DEFENSE.getScaleData(sp).setTargetScale(
							(float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(sp).getTargetScale(), 1 + vars.Resistans));
					int percent = (int) (vars.Resistans * 100);
					sp.displayClientMessage(Component.literal("§eDefense upgraded! §7(-" + cost + " SP) §e+" + percent + "%"), false);
				}

				case "attack_speed" -> {
					int cost = 2;
					int maxLevel = isGiant ? 25 : 50;

					if (vars.IndSpeed < 10) { sp.displayClientMessage(Component.literal("§cRequires Movement Speed Lv.10!"), true); return; }
					if (vars.INDStrenge < 5) { sp.displayClientMessage(Component.literal("§cRequires Strength Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDSpeedAttack >= maxLevel) { sp.displayClientMessage(Component.literal("§cAttack Speed is maxed out!"), true); return; }

					vars.INDSpeedAttack += 1;
					vars.SkillPoint -= cost;
					vars.markSyncDirty();

					if (sp.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
						sp.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(4.0 * (1 + vars.INDSpeedAttack * 0.02));
					}
					int percent = (int) (vars.INDSpeedAttack * 2);
					sp.displayClientMessage(Component.literal("§6Attack Speed upgraded! §7(-" + cost + " SP) §6+" + percent + "%"), false);
				}

				case "mana" -> {
					int currentLevel = (int) vars.INDMana;
					int cost;
					if (currentLevel < 50) cost = 1;
					else if (currentLevel < 100) cost = 2;
					else cost = 3;

					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }

					vars.INDMana += 1;
					vars.max_mana += 25;
					vars.SkillPoint -= cost;
					vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§bMana upgraded! §7(-" + cost + " SP) §bMax Mana: " + (int) vars.max_mana), false);
				}

				case "mana_regen" -> {
					int cost = 1; int maxLevel = 50;
					if (vars.INDMana < 5) { sp.displayClientMessage(Component.literal("§cRequires Mana Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDManaRegen >= maxLevel) { sp.displayClientMessage(Component.literal("§cMana Regen is maxed out!"), true); return; }
					vars.INDManaRegen += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§bMana Regen upgraded! §7(-" + cost + " SP) §b+" + (int)(vars.INDManaRegen * 5) + "%"), false);
				}

				case "magic_power" -> {
					int cost = 1; int maxLevel = 100;
					if (vars.INDMana < 5) { sp.displayClientMessage(Component.literal("§cRequires Mana Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDMagicPower >= maxLevel) { sp.displayClientMessage(Component.literal("§cMagic Power is maxed out!"), true); return; }
					vars.INDMagicPower += 1; vars.MagicPower += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§dMagic Power upgraded! §7(-" + cost + " SP) §d+" + (int) vars.MagicPower), false);
				}

				case "armor_pen" -> {
					int cost = 1; int maxLevel = 30;
					if (vars.INDStrenge < 10) { sp.displayClientMessage(Component.literal("§cRequires Strength Lv.10!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDArmorPen >= maxLevel) { sp.displayClientMessage(Component.literal("§cArmor Penetration is maxed!"), true); return; }
					vars.INDArmorPen += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§6Armor Pen upgraded! §7(-" + cost + " SP) §6" + (int) vars.INDArmorPen + "%"), false);
				}

				case "crit_damage" -> {
					int cost = 2; int maxLevel = 25;
					if (vars.INDStrenge < 15) { sp.displayClientMessage(Component.literal("§cRequires Strength Lv.15!"), true); return; }
					if (vars.IndSpeed < 20) { sp.displayClientMessage(Component.literal("§cRequires Speed Lv.20!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDCritDamage >= maxLevel) { sp.displayClientMessage(Component.literal("§cCrit Damage is maxed!"), true); return; }
					vars.INDCritDamage += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§cCrit Damage upgraded! §7(-" + cost + " SP) §cx" + String.format("%.2f", 1.5 + vars.INDCritDamage * 0.02)), false);
				}

				case "crit_chance" -> {
					int cost = 2; int maxLevel = 30;
					if (vars.INDCritDamage < 5) { sp.displayClientMessage(Component.literal("§cRequires Crit Damage Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					if (vars.INDCritChance >= maxLevel) { sp.displayClientMessage(Component.literal("§cCrit Chance is maxed!"), true); return; }
					vars.INDCritChance += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§cCrit Chance upgraded! §7(-" + cost + " SP) §c" + (int) vars.INDCritChance + "%"), false);
				}

				case "evasion" -> {
					int cost = 3;
					if (vars.IndSpeed < 5) { sp.displayClientMessage(Component.literal("§cRequires Movement Speed Lv.5!"), true); return; }
					if (vars.INDresist < 5) { sp.displayClientMessage(Component.literal("§cRequires Defense Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.INDplayerescape >= 10.0) { sp.displayClientMessage(Component.literal("§cEvasion is maxed out! (10%)"), true); return; }
					vars.INDplayerescape += 0.5; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§aEvasion upgraded! §7(-" + cost + " SP) §aChance: " + String.format("%.1f", vars.INDplayerescape) + "%"), false);
				}

				case "double_jump" -> {
					int cost = 10;
					if (vars.IndSpeed < 15) { sp.displayClientMessage(Component.literal("§cRequires Speed Lv.15!"), true); return; }
					if (vars.INDDoubleJump >= 1) { sp.displayClientMessage(Component.literal("§aDouble Jump already learned!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points!"), true); return; }
					vars.INDDoubleJump = 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§aDouble Jump learned!"), false);
				}

				case "adrenaline" -> {
					int cost = 10;
					int healthLevel = (int) (vars.Health / 2.0);
					if (healthLevel < 15) { sp.displayClientMessage(Component.literal("§cRequires Health Lv.15!"), true); return; }
					if (vars.IndSpeed < 5) { sp.displayClientMessage(Component.literal("§cRequires Movement Speed Lv.5!"), true); return; }
					if (vars.INDAdrenaline >= 5) { sp.displayClientMessage(Component.literal("§eAdrenaline is maxed! (Lv.5)"), true); return; }

					int nextLevel = (int) vars.INDAdrenaline + 1;
					int defenseReq = nextLevel <= 1 ? 0 : nextLevel == 2 ? 5 : nextLevel == 3 ? 10 : nextLevel == 4 ? 15 : 20;
					if (defenseReq > 0 && vars.INDresist < defenseReq) {
						sp.displayClientMessage(Component.literal("§cAdrenaline Lv." + nextLevel + " requires Defense Lv." + defenseReq + "!"), true);
						return;
					}
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }

					vars.INDAdrenaline += 1;
					vars.SkillPoint -= cost;
					vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§6Adrenaline upgraded to Lv." + (int) vars.INDAdrenaline + "!"), false);
				}

				case "dash" -> {
					int cost = 5; int maxLevel = isGiant ? 5 : 10;
					if (vars.IndSpeed < 5) { sp.displayClientMessage(Component.literal("§cRequires Movement Speed Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.INDDash >= maxLevel) { sp.displayClientMessage(Component.literal("§cDash is maxed out!"), true); return; }
					vars.INDDash += 1; vars.SkillPoint -= cost; vars.AvailableDashes = vars.INDDash; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§bDash upgraded! §7(-" + cost + " SP) §bMax dashes: " + (int) vars.INDDash), false);
				}

				case "dash_regen" -> {
					int cost = 2; int maxLevel = isGiant ? 3 : 5; int reductionPerLevel = isGiant ? 15 : 10;
					if (vars.INDDash < 1) { sp.displayClientMessage(Component.literal("§cRequires Dash Lv.1!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.INDDashRegen >= maxLevel) { sp.displayClientMessage(Component.literal("§cDash Recovery is maxed out!"), true); return; }
					vars.INDDashRegen += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§aDash Recovery upgraded! §7(-" + cost + " SP) §aRegen time -" + (int)(vars.INDDashRegen * reductionPerLevel) + "%"), false);
				}

				case "phase" -> {
					int cost = 20;
					if (vars.INDPhase >= 1) { vars.DashStyle = 1; vars.markSyncDirty(); sp.displayClientMessage(Component.literal("§bDash Style set: PHASE"), true); return; }
					if (vars.INDDash < 3) { sp.displayClientMessage(Component.literal("§cRequires Dash Lv.3!"), true); return; }
					if (vars.INDresist < 5) { sp.displayClientMessage(Component.literal("§cRequires Defense Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					vars.INDPhase = 1; vars.DashStyle = 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§bPHASE learned! §7(Selected)"), false);
				}

				case "impact" -> {
					int cost = 20;
					if (vars.INDImpact >= 1) { vars.DashStyle = 2; vars.markSyncDirty(); sp.displayClientMessage(Component.literal("§cDash Style set: IMPACT"), true); return; }
					if (vars.INDDash < 3) { sp.displayClientMessage(Component.literal("§cRequires Dash Lv.3!"), true); return; }
					if (vars.INDStrenge < 5) { sp.displayClientMessage(Component.literal("§cRequires Strength Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					vars.INDImpact = 1; vars.DashStyle = 2; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§cIMPACT learned! §7(Selected)"), false);
				}

				case "blitz" -> {
					int cost = 20;
					if (vars.INDBlitz >= 1) { vars.DashStyle = 3; vars.markSyncDirty(); sp.displayClientMessage(Component.literal("§eDash Style set: BLITZ"), true); return; }
					if (vars.INDDash < 3) { sp.displayClientMessage(Component.literal("§cRequires Dash Lv.3!"), true); return; }
					if (vars.INDSpeedAttack < 5) { sp.displayClientMessage(Component.literal("§cRequires Attack Speed Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					vars.INDBlitz = 1; vars.DashStyle = 3; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§eBLITZ learned! §7(Selected)"), false);
				}

				case "shadow_step" -> {
					int cost = 20;
					if (vars.INDShadowStep >= 1) { vars.ReversalStyle = 1; vars.markSyncDirty(); sp.displayClientMessage(Component.literal("§aReversal Style set: Shadow Step"), true); return; }
					int evasionLevel = (int) (vars.INDplayerescape / 0.5);
					if (vars.IndSpeed < 10) { sp.displayClientMessage(Component.literal("§cRequires Movement Speed Lv.10!"), true); return; }
					if (evasionLevel < 5) { sp.displayClientMessage(Component.literal("§cRequires Evasion Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					vars.INDShadowStep = 1; vars.ReversalStyle = 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§aShadow Step learned! §7(Selected)"), false);
				}

				case "rebound_strike" -> {
					int cost = 20;
					if (vars.INDReboundStrike >= 1) { vars.ReversalStyle = 2; vars.markSyncDirty(); sp.displayClientMessage(Component.literal("§aReversal Style set: Rebound Strike"), true); return; }
					int evasionLevel = (int) (vars.INDplayerescape / 0.5);
					if (vars.IndSpeed < 10) { sp.displayClientMessage(Component.literal("§cRequires Movement Speed Lv.10!"), true); return; }
					if (evasionLevel < 5) { sp.displayClientMessage(Component.literal("§cRequires Evasion Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					vars.INDReboundStrike = 1; vars.ReversalStyle = 2; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§aRebound Strike learned! §7(Selected)"), false);
				}

				case "solar_plexus" -> {
					int cost = 20;
					if (vars.INDSolarPlexus >= 1) { vars.ReversalStyle = 3; vars.markSyncDirty(); sp.displayClientMessage(Component.literal("§aReversal Style set: Solar Plexus"), true); return; }
					int evasionLevel = (int) (vars.INDplayerescape / 0.5);
					if (vars.IndSpeed < 10) { sp.displayClientMessage(Component.literal("§cRequires Movement Speed Lv.10!"), true); return; }
					if (evasionLevel < 5) { sp.displayClientMessage(Component.literal("§cRequires Evasion Lv.5!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					vars.INDSolarPlexus = 1; vars.ReversalStyle = 3; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§aSolar Plexus learned! §7(Selected)"), false);
				}

				case "medical_discipline" -> {
					int cost = 4; int maxLevel = 5;
					int healthLevel = (int) (vars.Health / 2.0);
					if (healthLevel < 10) { sp.displayClientMessage(Component.literal("§cRequires Health Lv.10!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.INDMedicalDiscipline >= maxLevel) { sp.displayClientMessage(Component.literal("§cMedical Discipline is maxed!"), true); return; }
					vars.INDMedicalDiscipline += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§cMedical Discipline upgraded! Lv." + (int) vars.INDMedicalDiscipline), false);
				}

				case "healthy_guard" -> {
					int cost = 5; int maxLevel = 4;
					int healthLevel = (int) (vars.Health / 2.0);
					if (healthLevel < 25) { sp.displayClientMessage(Component.literal("§cRequires Health Lv.25!"), true); return; }
					if (vars.INDresist < 5) { sp.displayClientMessage(Component.literal("§cRequires Defense Lv.5!"), true); return; }
					if (vars.INDMedicalDiscipline < 1) { sp.displayClientMessage(Component.literal("§cRequires Medical Discipline!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.INDHealthyGuard >= maxLevel) { sp.displayClientMessage(Component.literal("§cHealthy Guard is maxed!"), true); return; }
					vars.INDHealthyGuard += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§cHealthy Guard upgraded! Lv." + (int) vars.INDHealthyGuard), false);
				}

				case "anti_crit_padding" -> {
					int cost = 6; int maxLevel = 3;
					int healthLevel = (int) (vars.Health / 2.0);
					if (healthLevel < 50) { sp.displayClientMessage(Component.literal("§cRequires Health Lv.50!"), true); return; }
					if (vars.INDresist < 10) { sp.displayClientMessage(Component.literal("§cRequires Defense Lv.10!"), true); return; }
					if (vars.INDHealthyGuard < 1) { sp.displayClientMessage(Component.literal("§cRequires Healthy Guard!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.INDAntiCritPadding >= maxLevel) { sp.displayClientMessage(Component.literal("§cAnti-Crit Padding is maxed!"), true); return; }
					vars.INDAntiCritPadding += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§cAnti-Crit Padding upgraded! Lv." + (int) vars.INDAntiCritPadding), false);
				}

				case "second_wind" -> {
					int cost = 8; int maxLevel = 3;
					int healthLevel = (int) (vars.Health / 2.0);
					if (healthLevel < 80) { sp.displayClientMessage(Component.literal("§cRequires Health Lv.80!"), true); return; }
					if (vars.INDresist < 15) { sp.displayClientMessage(Component.literal("§cRequires Defense Lv.15!"), true); return; }
					if (vars.INDAntiCritPadding < 1) { sp.displayClientMessage(Component.literal("§cRequires Anti-Crit Padding!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true); return; }
					if (vars.INDSecondWind >= maxLevel) { sp.displayClientMessage(Component.literal("§cSecond Wind is maxed!"), true); return; }
					vars.INDSecondWind += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§cSecond Wind upgraded! Lv." + (int) vars.INDSecondWind), false);
				}

				case "race_ability_1" -> {
					int cost = 15; int maxLevel = 3;
					if (vars.Unlock1 >= maxLevel) { sp.displayClientMessage(Component.literal("§cRace Ability I is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.Unlock1 += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§dRace Ability I upgraded! Lv." + (int)vars.Unlock1), false);
				}

				case "race_ability_2" -> {
					int cost = 15; int maxLevel = 3;
					if (vars.Unlock2 >= maxLevel) { sp.displayClientMessage(Component.literal("§cRace Ability II is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.Unlock2 += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§dRace Ability II upgraded! Lv." + (int)vars.Unlock2), false);
				}

				case "race_ability_3" -> {
					int cost = 15; int maxLevel = 3;
					if (vars.Unlock3 >= maxLevel) { sp.displayClientMessage(Component.literal("§cRace Ability III is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.Unlock3 += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§dRace Ability III upgraded! Lv." + (int)vars.Unlock3), false);
				}

				case "race_ability_4" -> {
					int cost = 15; int maxLevel = 3;
					if (vars.Unlock4 >= maxLevel) { sp.displayClientMessage(Component.literal("§cRace Ability IV is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.Unlock4 += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§dRace Ability IV upgraded! Lv." + (int)vars.Unlock4), false);
				}

				case "race_ability_5" -> {
					int cost = 15; int maxLevel = 3;
					if (vars.Unlock5 >= maxLevel) { sp.displayClientMessage(Component.literal("§cRace Ability V is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.Unlock5 += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§dRace Ability V upgraded! Lv." + (int)vars.Unlock5), false);
				}

				case "unlock_wings" -> {
					if (vars.Demon < 1) { sp.displayClientMessage(Component.literal("§cOnly Demons can unlock wings this way!"), true); return; }
					if (vars.DemonUnlockFly >= 1) { sp.displayClientMessage(Component.literal("§aWings already unlocked!"), true); return; }
					if (vars.SkillPoint < 30) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need 30"), true); return; }
					vars.DemonUnlockFly = 1; vars.SkillPoint -= 30; vars.markSyncDirty();
					sp.displayClientMessage(Component.literal("§5✦ Wings unlocked! §7You can now fly."), false);
				}

				case "flight_speed" -> {
					int maxLevel = 20;
					int cost = 3 + (int)(vars.INDFlightSpeed / 5);
					if (vars.INDFlightSpeed >= maxLevel) { sp.displayClientMessage(Component.literal("§cFlight Speed is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.INDFlightSpeed += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					int percent = (int)(vars.INDFlightSpeed * 4);
					sp.displayClientMessage(Component.literal("§bFlight Speed Lv." + (int)vars.INDFlightSpeed + "/20 §7(+" + percent + "%)"), false);
				}

				case "dive_boost" -> {
					int maxLevel = 20;
					int cost = 3 + (int)(vars.INDDiveBoost / 5);
					if (vars.INDDiveBoost >= maxLevel) { sp.displayClientMessage(Component.literal("§cDive Boost is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.INDDiveBoost += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					int percent = (int)(vars.INDDiveBoost * 6);
					sp.displayClientMessage(Component.literal("§bDive Boost Lv." + (int)vars.INDDiveBoost + "/20 §7(+" + percent + "%)"), false);
				}

				case "boost_speed" -> {
					int maxLevel = 20;
					int cost = 4 + (int)(vars.INDBoostSpeed / 4);
					if (vars.INDBoostSpeed >= maxLevel) { sp.displayClientMessage(Component.literal("§cBoost Speed is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.INDBoostSpeed += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					int percent = (int)(vars.INDBoostSpeed * 5);
					sp.displayClientMessage(Component.literal("§bBoost Speed Lv." + (int)vars.INDBoostSpeed + "/20 §7(+" + percent + "%)"), false);
				}

				case "aerial_agility" -> {
					int maxLevel = 20;
					int cost = 4 + (int)(vars.INDAerialAgility / 4);
					if (vars.INDAerialAgility >= maxLevel) { sp.displayClientMessage(Component.literal("§cAerial Agility is maxed!"), true); return; }
					if (vars.SkillPoint < cost) { sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true); return; }
					vars.INDAerialAgility += 1; vars.SkillPoint -= cost; vars.markSyncDirty();
					int percent = (int)(15 + vars.INDAerialAgility * 3);
					sp.displayClientMessage(Component.literal("§bAerial Agility Lv." + (int)vars.INDAerialAgility + "/20 §7(" + percent + "% control)"), false);
				}

				case "sustained_boost" -> {
					int maxLevel = 100;
					int cost = 1;

					int lvl = (int) vars.INDSustainedBoost;
					if (lvl >= maxLevel) {
						sp.displayClientMessage(Component.literal("§cFlight Energy is maxed! (Lv.100)"), true);
						return;
					}
					if (vars.SkillPoint < cost) {
						sp.displayClientMessage(Component.literal("§cNot enough SP! Need " + cost), true);
						return;
					}

					vars.INDSustainedBoost = lvl + 1;
					vars.SkillPoint -= cost;

					double newMax = calcMaxFlightEnergy(vars);
					vars.FlightEnergy = clamp(vars.FlightEnergy + 29.0, 0.0, newMax);

					vars.markSyncDirty();

					sp.displayClientMessage(
							Component.literal("§bFlight Energy Lv." + (int)vars.INDSustainedBoost + "/100 §7(Max: " + (int)newMax + ")"),
							false
					);
				}

				default -> {}
			}
		});
	};
}