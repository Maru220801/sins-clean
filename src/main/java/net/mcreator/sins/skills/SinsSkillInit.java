package net.mcreator.sins.skills;

import net.mcreator.sins.procedures.GodlessHealOneHoldProcedure;
import net.mcreator.sins.procedures.GodlessHealOneReleaseProcedure;
import net.mcreator.sins.procedures.GodSwordGiveProcedure;
import net.mcreator.sins.procedures.GodSplashHealProcedure;
import net.mcreator.sins.procedures.GodlessRayHoldProcedure;
import net.mcreator.sins.procedures.GodlessRayReleaseProcedure;
import net.mcreator.sins.procedures.GodSplashHpProcedure;
import net.mcreator.sins.procedures.GodSplashStrengthProcedure;
import net.mcreator.sins.procedures.GodSplashSpeedProcedure;
import net.mcreator.sins.procedures.GodSplashAttackSpeedProcedure;
import net.mcreator.sins.procedures.GracePulseProcedure;
import net.mcreator.sins.procedures.RadiantDashProcedure;
import net.mcreator.sins.procedures.HolyRepulsionProcedure;
import net.mcreator.sins.procedures.HolyPullProcedure;
import net.mcreator.sins.procedures.LightSpearProcedure;
import net.mcreator.sins.procedures.HeavenlyJudgmentHoldProcedure;
import net.mcreator.sins.procedures.HeavenlyJudgmentReleaseProcedure;
import net.mcreator.sins.procedures.DivineChantHoldProcedure;
import net.mcreator.sins.procedures.SealOfLightProcedure;
import net.mcreator.sins.procedures.DivineChantReleaseProcedure;
import net.mcreator.sins.procedures.SmallArkProcedure;
import net.mcreator.sins.procedures.SacredBarrierHoldProcedure;
import net.mcreator.sins.procedures.SacredBarrierReleaseProcedure;
import net.mcreator.sins.procedures.SacredBarrierProcedure;
import net.mcreator.sins.procedures.MassHolySpearsHoldProcedure;
import net.mcreator.sins.procedures.StarfallProcedure;
import net.mcreator.sins.procedures.SoulDrainCastProcedure;
import net.mcreator.sins.procedures.AbyssTentaclesToggleProcedure;
import net.mcreator.sins.procedures.AbyssTenWalkProcedure;
import net.mcreator.sins.procedures.AbyssTenGrabProcedure;
import net.mcreator.sins.procedures.AbyssTenImpaleProcedure;
import net.mcreator.sins.procedures.AbyssTenWhirlwindProcedure;
import net.mcreator.sins.procedures.AbyssTenShieldProcedure;
import net.mcreator.sins.procedures.AbyssTenSlamProcedure;
import net.mcreator.sins.procedures.HellfireProjectileProcedure;
import net.mcreator.sins.procedures.HellfireCloakProcedure;
import net.mcreator.sins.procedures.GehennaProcedure;
import net.mcreator.sins.procedures.HellfirePillarProcedure;
import net.mcreator.sins.procedures.InfernoDashProcedure;
import net.mcreator.sins.procedures.HellfireMarkProcedure;
import net.mcreator.sins.procedures.GehennaOrbProcedure;
import net.mcreator.sins.procedures.AshGroundProcedure;
import net.mcreator.sins.procedures.ApocalypseProcedure;
import net.mcreator.sins.procedures.HellfireBirdProcedure;
import net.mcreator.sins.procedures.DemonFlightSkillProcedure;
import net.mcreator.sins.procedures.PurpleOrbProcedure;
import net.mcreator.sins.procedures.KamiChigiriProcedure;
import net.mcreator.sins.procedures.SupernovaProcedure;
import net.mcreator.sins.procedures.DivineThousandCutsProcedure;

public class SinsSkillInit {

	public static void init() {
		// ===== GOD =====
		SkillRegistry.register(new Skill.Builder("god_core", 1)
			.name("God Core")
			.description("The source of divine power")
			.race("god")
			.x(0)
			.y(0)
			.center(true)
			.maxLevel(1)
			.upgradeCost(0)
			.passive(true)
			.color(0xCCCCCC)
			.checked(true)
			.build());

		SkillRegistry.register(new Skill.Builder("godless_heal_1", 2)
			.name("Godless Heal")
			.description("Hold to heal yourself, Shift to heal an ally")
			.race("god")
			.x(-260)
			.y(0)
			.maxLevel(5)
			.upgradeCost(2)
			.mana(10)
			.passive(false)
			.requires("god_core", 1)
			.checked(true)
			.onHold(ctx -> {
				GodlessHealOneHoldProcedure.execute(ctx.world, ctx.entity);
			})
			.onRelease(ctx -> {
				GodlessHealOneReleaseProcedure.execute(ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("god_light_sword", 3)
			.name("Holy Sword")
			.description("Create a sword out of light")
			.race("god")
			.x(100)
			.y(240)
			.maxLevel(5)
			.upgradeCost(2)
			.mana(120)
			.cooldown(400)
			.passive(false)
			.color(0xFFF2A0)
			.requires("god_core", 1)
			.checked(true)
			.onUse(ctx -> {
				GodSwordGiveProcedure.execute(ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("god_splash_heal", 4)
			.name("Divine healing")
			.description("Healing you and your team, heals by radius")
			.race("god")
			.x(-430)
			.y(0)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(500)
			.cooldown(1000)
			.passive(false)
			.color(0xFFF2A0)
			.requires("godless_heal_1", 3)
			.checked(true)
			.onUse(ctx -> {
				GodSplashHealProcedure.execute(ctx.world, ctx.x, ctx.y, ctx.z, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("godless_ray", 5)
			.name("Divine Ray")
			.description("Channel a divine ray in front of you")
			.race("god")
			.x(-397)
			.y(-165)
			.maxLevel(10)
			.upgradeCost(4)
			.passive(false)
			.color(0xFFF2A0)
			.requires("god_splash_heal", 5)
			.checked(true)
			.holdTimer()
			.onHold(ctx -> {
				GodlessRayHoldProcedure.execute(ctx.world, ctx.entity);
			})
			.onRelease(ctx -> {
				GodlessRayReleaseProcedure.execute(ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("god_splash_buff_hp", 6)
			.name("Divine Vitality")
			.description("Increase the maximum health of all nearby teammates")
			.race("god")
			.x(-240)
			.y(-100)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(140)
			.cooldown(2400)
			.passive(false)
			.color(0xFFEF6A6A)
			.requires("god_core", 1)
			.checked(true)
			.castTime(40)
			.cancelOnRelease()
			.cancelOnDamage()
			.castBar()
			.onUse(ctx -> {
				GodSplashHpProcedure.execute(ctx.world, ctx.x, ctx.y, ctx.z, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("god_splash_buff_strength", 7)
			.name("Divine Strength")
			.description("Increase the strength of all nearby teammates")
			.race("god")
			.x(-184)
			.y(-184)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(120)
			.cooldown(2400)
			.passive(false)
			.color(0xFFFFA84A)
			.requires("god_core", 1)
			.checked(true)
			.castTime(40)
			.cancelOnRelease()
			.cancelOnDamage()
			.castBar()
			.onUse(ctx -> {
				GodSplashStrengthProcedure.execute(ctx.world, ctx.x, ctx.y, ctx.z, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("god_splash_buff_speed", 9)
			.name("Divine Speed")
			.description("Increase the movement speed of all nearby teammates")
			.race("god")
			.x(-100)
			.y(240)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(100)
			.cooldown(2400)
			.passive(false)
			.color(0xFF66E0A3)
			.requires("god_core", 1)
			.checked(true)
			.castTime(40)
			.cancelOnRelease()
			.cancelOnDamage()
			.castBar()
			.onUse(ctx -> {
				GodSplashSpeedProcedure.execute(ctx.world, ctx.x, ctx.y, ctx.z, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("god_splash_buff_attack_speed", 10)
			.name("Divine Attack Speed")
			.description("Increase the attack speed of all nearby teammates")
			.race("god")
			.x(0)
			.y(260)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(110)
			.cooldown(2400)
			.passive(false)
			.color(0xFF7ACBFF)
			.requires("god_core", 1)
			.checked(true)
			.castTime(40)
			.cancelOnRelease()
			.cancelOnDamage()
			.castBar()
			.onUse(ctx -> {
				GodSplashAttackSpeedProcedure.execute(ctx.world, ctx.x, ctx.y, ctx.z, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("grace_pulse", 11)
			.name("Grace Pulse")
			.description("Release three waves of holy light in a cone")
			.race("god")
			.x(240)
			.y(-100)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(110)
			.cooldown(220)
			.passive(false)
			.color(0xFFF2A0)
			.requires("god_core", 1)
			.checked(true)
			.onUse(ctx -> {
				GracePulseProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("radiant_dash", 12)
			.name("Radiant Dash")
			.description("Dash forward, blinding and damaging enemies on your path")
			.race("god")
			.x(260)
			.y(0)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(60)
			.cooldown(100)
			.passive(false)
			.color(0xFFFFD77A)
			.requires("god_core", 1)
			.checked(true)
			.onUse(ctx -> {
				RadiantDashProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("holy_repulsion", 13)
			.name("Holy Repulsion")
			.description("Launch a holy burst that blinds and knocks enemies away")
			.race("god")
			.x(184)
			.y(184)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(95)
			.cooldown(220)
			.passive(false)
			.color(0xFFF2A0)
			.requires("god_core", 1)
			.checked(true)
			.onUse(ctx -> {
				HolyRepulsionProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("holy_pull", 14)
			.name("Holy Pull")
			.description("Launch a sphere of light that pulls enemies inward")
			.race("god")
			.x(240)
			.y(100)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(100)
			.cooldown(220)
			.passive(false)
			.color(0xFFE9D8A6)
			.requires("god_core", 1)
			.checked(true)
			.onUse(ctx -> {
				HolyPullProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("light_spear", 15)
			.name("Light Spear")
			.description("Summon a spear of light to strike the point you are looking at")
			.race("god")
			.x(184)
			.y(-184)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(130)
			.cooldown(180)
			.passive(false)
			.color(0xFFFFF0B0)
			.requires("god_core", 1)
			.checked(true)
			.onUse(ctx -> {
				LightSpearProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("divine_chant", 16)
			.name("Divine Chant")
			.description("While held, restores mana to allies in a very large radius at the cost of your own mana")
			.race("god")
			.x(-100)
			.y(-240)
			.maxLevel(15)
			.upgradeCost(4)
			.mana(0)
			.cooldown(80)
			.passive(false)
			.color(0xFFF4C96B)
			.requires("god_core", 1)
			.checked(true)
			.holdTimer()
			.onHold(ctx -> {
				DivineChantHoldProcedure.execute(ctx.world, ctx.entity);
			})
			.onRelease(ctx -> {
				DivineChantReleaseProcedure.execute(ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("seal_of_light", 17)
			.name("Seal of Light")
			.description("Bless an ally with holy restoration or blind an enemy at close range")
			.race("god")
			.x(0)
			.y(-260)
			.maxLevel(15)
			.upgradeCost(4)
			.mana(90)
			.cooldown(160)
			.passive(false)
			.color(0xFFFFE08A)
			.requires("god_core", 1)
			.checked(true)
			.onUse(ctx -> {
				SealOfLightProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("heavenly_judgment", 18)
			.name("Heavenly Judgment")
			.description("Hold to charge a heavenly circle above the cast point, then release a descending judgment")
			.race("god")
			.x(100)
			.y(-240)
			.maxLevel(15)
			.upgradeCost(4)
			.mana(160)
			.cooldown(320)
			.passive(false)
			.color(0xFFFFF2B2)
			.requires("god_core", 1)
			.checked(true)
			.holdTimer()
			.onHold(ctx -> {
				HeavenlyJudgmentHoldProcedure.execute(ctx.world, ctx.entity);
			})
			.onRelease(ctx -> {
				HeavenlyJudgmentReleaseProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("small_ark", 19)
			.name("Small Ark")
			.description("Cast an ark on yourself, an ally or an enemy you are looking at")
			.race("god")
			.x(-240)
			.y(100)
			.maxLevel(15)
			.upgradeCost(4)
			.mana(180)
			.cooldown(360)
			.passive(false)
			.color(0xFFF5E6A8)
			.requires("god_core", 1)
			.checked(true)
			.castTime(30)
			.cancelOnRelease()
			.cancelOnDamage()
			.castBar()
			.onUse(ctx -> {
				SmallArkProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("sacred_barrier", 20)
			.name("Sacred Barrier")
			.description("Cast and hold a divine dome that heals allies and traps enemies inside")
			.race("god")
			.x(-184)
			.y(184)
			.maxLevel(15)
			.upgradeCost(4)
			.mana(140)
			.cooldown(240)
			.passive(false)
			.color(0xFFEEDC9A)
			.requires("god_core", 1)
			.checked(true)
			.castTime(30)
			.cancelOnRelease()
			.cancelOnDamage()
			.castBar()
			.holdTimer()
			.onUse(ctx -> {
				SacredBarrierProcedure.execute(ctx.world, ctx.entity);
			})
			.onHold(ctx -> {
				SacredBarrierHoldProcedure.execute(ctx.world, ctx.entity);
			})
			.onRelease(ctx -> {
				SacredBarrierReleaseProcedure.execute(ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("mass_holy_spears", 21)
			.name("Mass Holy Spears")
			.description("While held, miniature holy spears form behind you and launch at your target after a short delay")
			.race("god")
			.x(397)
			.y(-165)
			.maxLevel(15)
			.upgradeCost(5)
			.mana(0)
			.cooldown(140)
			.passive(false)
			.color(0xFFFFF4C2)
			.requires("light_spear", 5)
			.checked(true)
			.holdTimer()
			.onHold(ctx -> {
				MassHolySpearsHoldProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("starfall", 22)
			.name("Starfall")
			.description("Call down a storm of spiraling holy essence from the sky")
			.race("god")
			.x(304)
			.y(-304)
			.maxLevel(15)
			.upgradeCost(5)
			.mana(200)
			.cooldown(320)
			.passive(false)
			.color(0xFFFFEFB5)
			.requires("light_spear", 5)
			.checked(true)
			.onUse(ctx -> {
				StarfallProcedure.execute(ctx.world, ctx.entity);
			})
			.build());

		SkillRegistry.register(new Skill.Builder("god_wing_mastery", 23)
			.name("Celestial Wings")
			.description("Unlock wing upgrades for flight")
			.race("god")
			.x(0).y(420)
			.maxLevel(1)
			.upgradeCost(10)
			.passive(true)
			.color(0xFFF2A0)
			.requires("god_core", 1)
			.checked(true)
			.tags("fly", "wings", "mastery")
			.build());

		SkillRegistry.register(new Skill.Builder("god_wing_speed", 24)
			.name("Wings: Speed")
			.description("Improves boost speed")
			.race("god")
			.x(-220).y(520)
			.maxLevel(20)
			.upgradeCost(2)
			.passive(true)
			.color(0xFFFFD77A)
			.requires("god_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "speed")
			.build());

		SkillRegistry.register(new Skill.Builder("god_wing_stamina", 25)
			.name("Wings: Stamina")
			.description("Reduces boost energy cost")
			.race("god")
			.x(-440).y(520)
			.maxLevel(50)
			.upgradeCost(1)
			.passive(true)
			.color(0xFF86FAFF)
			.requires("god_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "stamina")
			.build());

		SkillRegistry.register(new Skill.Builder("god_wing_control", 26)
			.name("Wings: Control")
			.description("Improves maneuverability")
			.race("god")
			.x(0).y(560)
			.maxLevel(15)
			.upgradeCost(3)
			.passive(true)
			.color(0xFF7ACBFF)
			.requires("god_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "control")
			.build());

		SkillRegistry.register(new Skill.Builder("god_wing_dive", 27)
			.name("Wings: Dive")
			.description("Improves dive acceleration")
			.race("god")
			.x(220).y(520)
			.maxLevel(10)
			.upgradeCost(4)
			.passive(true)
			.color(0xFFFFE38A)
			.requires("god_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "dive")
			.build());

		SkillRegistry.register(new Skill.Builder("god_wing_capacity", 28)
			.name("Wings: Capacity")
			.description("Increases maximum flight energy")
			.race("god")
			.x(440).y(520)
			.maxLevel(30)
			.upgradeCost(2)
			.passive(true)
			.color(0xFFFFD700)
			.requires("god_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "capacity")
			.build());
		// ===== Demon =====

		SkillRegistry.register(new Skill.Builder("demon_core", 101)
		    .name("Demon Core")
		    .description("The source of demonic power")
 		    .race("demon")
 		    .x(0)
 		    .y(0)
 		    .center(true)
 		    .maxLevel(1)
 		    .upgradeCost(0)
 		    .passive(true)
 		    .color(0xFF8B0000)
 		    .checked(true)
 		    .build());

		  // === LEFT BRANCH ===
		  SkillRegistry.register(new Skill.Builder("soul_drain", 102)
		     .name("Soul Drain")
		     .description("Lock onto a target and drain their soul.")
		     .race("demon")
		     .x(-300).y(0)
		     .maxLevel(4)
    		    .upgradeCost(5)
    		    .mana(600)
    		    .cooldown(1800)
    		    .passive(false)
    		    .color(0xFF8B0000)
    		    .requires("demon_core", 1)
    		    .checked(true)
    		    .onUse(ctx -> {
    		        SoulDrainCastProcedure.execute(ctx.world, ctx.entity);
    		    })
    		    .build());

		  // === RIGHT BRANCH (ABYSS TENTACLES BASE) ===
		  SkillRegistry.register(new Skill.Builder("abyss_tentacles", 201)
    		   .name("Abyss Tentacles")
    		   .description("Manifest abyssal tentacles from your back.")
    		   .race("demon")
		     .x(420).y(0)
		     .maxLevel(20)
		     .upgradeCost(4)
		      .mana(80)
		      .cooldown(40)
		      .passive(false)
		      .color(0xFF3B0A57)
		      .requires("demon_core", 1)
		      .checked(true)
		      .onUse(ctx -> {
		          AbyssTentaclesToggleProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		  SkillRegistry.register(new Skill.Builder("abyss_tentacles_walk", 202)
		      .name("Abyss Tentacles: Walk")
		      .description("Tentacles Walk")
		      .race("demon")
		      .x(620).y(200)
		      .maxLevel(1)
		      .upgradeCost(10)
		      .color(0xFF3B0A57)
		      .requires("abyss_tentacles", 1)
		      .checked(true)
		      .onUse(ctx -> {
		          AbyssTenWalkProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		  SkillRegistry.register(new Skill.Builder("abyss_tentacles_grab", 203)
		      .name("Abyss Tentacles: Grab")
		      .description("Grab and pull target")
		      .race("demon")
		      .x(620).y(70)
		      .maxLevel(1)
		      .upgradeCost(12)
		      .color(0xFF5A0E7A)
		      .requires("abyss_tentacles", 1)
		      .checked(true)
		      .onUse(ctx -> {
		          AbyssTenGrabProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		  SkillRegistry.register(new Skill.Builder("abyss_tentacles_impale", 204)
		      .name("Abyss Tentacles: Impale")
		      .description("Impale and pin target")
		      .race("demon")
		      .x(850).y(70)
		      .maxLevel(1)
		      .upgradeCost(15)
		      .color(0xFF6B123A)
		      .requires("abyss_tentacles_grab", 1)
		      .checked(true)
		      .onUse(ctx -> {
		          AbyssTenImpaleProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		  SkillRegistry.register(new Skill.Builder("abyss_tentacles_whirlwind", 205)
		      .name("Abyss Tentacles: Whirlwind")
		      .description("Spin all tentacles around you")
		      .race("demon")
		      .x(620).y(-70)
		      .maxLevel(1)
		      .upgradeCost(18)
		      .color(0xFF4020A0)
		      .requires("abyss_tentacles", 1)
		      .checked(true)
		      .onUse(ctx -> {
		          AbyssTenWhirlwindProcedure.execute(ctx.world, ctx.entity);
		      })
		     .build());

		  SkillRegistry.register(new Skill.Builder("abyss_tentacles_shield", 206)
		      .name("Abyss Tentacles: Shield")
		      .description("Shield yourself with tentacles")
		     .race("demon")
		     .x(850).y(-70)
		     .maxLevel(1)
		     .upgradeCost(16)
		     .color(0xFF2D5B8A)
		     .requires("abyss_tentacles_whirlwind", 1)
		     .checked(true)
		     .onUse(ctx -> {
		         AbyssTenShieldProcedure.execute(ctx.world, ctx.entity);
		     })
		     .build());

		  SkillRegistry.register(new Skill.Builder("abyss_tentacles_slam", 207)
		      .name("Abyss Tentacles: Ground Slam")
		      .description("Smash the ground with all tentacles")
		     .race("demon")
    		    .x(620).y(-200)
		     .maxLevel(1)
    		    .upgradeCost(20)
    		    .color(0xFF8A2D2D)
    		    .requires("abyss_tentacles", 1)
    		    .checked(true)
    		    .onUse(ctx -> {
		       AbyssTenSlamProcedure.execute(ctx.world, ctx.entity);
		   })
		   .build());

		  // Центр ветки адского пламени
		  SkillRegistry.register(new Skill.Builder("hellfire_core", 208)
		      .name("Hellfire Core")
		      .description("Unlock the power of Hellfire")
		      .race("demon")
		      .x(0).y(-150)
		      .maxLevel(1)
		      .upgradeCost(15)
		      .color(0xFFFF4500)
		      .requires("demon_core", 1)
		      .checked(true)
		      .tags("hellfire", "buff")
		      .build());

		  // --- СНАРЯД АДСКОГО ПЛАМЕНИ ---
		  SkillRegistry.register(new Skill.Builder("hellfire_projectile", 209)
		      .name("Hellfire Projectile")
		      .description("Fast fireball that ignores fire resistance")
		      .race("demon")
		      .x(-100).y(-200)
		      .maxLevel(5)
		      .upgradeCost(5)
		      .mana(15)
		      .cooldown(20)
		      .color(0xFFFF4500)
		      .requires("hellfire_core", 1)
		      .checked(true)
		      .tags("hellfire", "projectile")
		     .onUse(ctx -> {
		          HellfireProjectileProcedure.execute(ctx.world, ctx.entity);
		     })
		     .build());

		  // --- ПОКРОВ АДСКОГО ПЛАМЕНИ ---
		  SkillRegistry.register(new Skill.Builder("hellfire_cloak", 210)
		      .name("Hellfire Cloak")
		      .description("Cover yourself in hellfire. Attackers get burned and knocked back")
		      .race("demon")
		      .x(0).y(-250)
		      .maxLevel(15)
		      .upgradeCost(7)
		      .mana(30)
		      .cooldown(400)
		      .color(0xFFFF6600)
		      .requires("hellfire_core", 1)
		      .checked(true)
		      .tags("hellfire", "buff")
		      .onUse(ctx -> {
		          HellfireCloakProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		  // --- ГЕЕННА (КАСТ -> ВЫСТРЕЛ) ---
		  SkillRegistry.register(new Skill.Builder("gehenna", 211)
		      .name("Gehenna")
		      .description("Release a stream of hellfire that ignores fire resistance")
		      .race("demon")
		      .x(100).y(-200)
		      .maxLevel(15)
		     .upgradeCost(2)
		     .mana(25)
		     .cooldown(60)
		     .color(0xFFFF3300)
		     .requires("hellfire_core", 1)
		     .checked(true)
		     .tags("hellfire", "aoe")
		     .castTime(30)
		     .cancelOnRelease()
		     .cancelOnDamage()
		     .castBar()
		     .onUse(ctx -> {
		         GehennaProcedure.execute(ctx.world, ctx.entity);
		     })
		     .build());

		  // --- СТОЛП ПЛАМЕНИ ---
		  SkillRegistry.register(new Skill.Builder("hellfire_pillar", 212)
		      .name("Hellfire Pillar")
		      .description("A geyser of hellfire erupts at target location, launching enemies upward")
		      .race("demon")
		      .x(150).y(-300)
		      .maxLevel(30)
		      .upgradeCost(5)
		      .mana(20)
		      .cooldown(600)
		     .color(0xFFFF2200)
		     .requires("gehenna", 1)
		     .checked(true)
		     .tags("hellfire", "aoe", "cc")
		     .onUse(ctx -> {
		         HellfirePillarProcedure.execute(ctx.world, ctx.entity);
		     })
		     .build());

		  // --- ИНФЕРНО-РЫВОК ---
		  SkillRegistry.register(new Skill.Builder("inferno_dash", 213)
		      .name("Inferno Dash")
		      .description("Transform into a fireball and dash forward, grabbing enemies")
		      .race("demon")
		      .x(-100).y(-300)
		      .maxLevel(10)
		      .upgradeCost(2)
		      .mana(35)
		      .cooldown(200)
		      .color(0xFFFF5500)
		      .requires("hellfire_core", 1)
		      .checked(true)
		      .tags("hellfire", "dash")
		      .onUse(ctx -> {
		          InfernoDashProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		  // --- МЕТКА ПЕПЛА ---
		  SkillRegistry.register(new Skill.Builder("hellfire_mark", 214)
		      .name("Ash Mark")
		      .description("Mark an enemy with invisible hellfire spark. Activate to ignite")
		      .race("demon")
		      .x(0).y(-350)
		      .maxLevel(15)
		      .upgradeCost(1)
		      .mana(10)
		      .cooldown(100)
		      .color(0xFF882200)
		      .requires("hellfire_cloak", 1)
		      .checked(true)
		      .tags("hellfire", "debuff")
		      .onUse(ctx -> {
		          HellfireMarkProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		// --- ШАР ГЕЕННЫ (ЗАРЯЖАЕМЫЙ) ---
		SkillRegistry.register(new Skill.Builder("gehenna_orb", 215)
  		  .name("Gehenna Orb")
 		   .description("Hold to charge a sphere of hellfire. Release to launch it")
 		   .race("demon")
 		   .x(200).y(-200)
 		   .maxLevel(25)
 		   .upgradeCost(5)
 		   .mana(20) // Платишь 20 маны при отпускании
 		   .cooldown(40)
 		   .color(0xFFCC2200)
  		  .requires("hellfire_core", 1)
 		   .checked(true)
  		  .tags("hellfire", "projectile", "charge")
		  .overcharge(true)
  		  .holdTimer()
   		 .holdSpeedModifier(0.5f) // Замедление 50% при зарядке
   		 .onRelease((ctx) -> GehennaOrbProcedure.execute(ctx.world, ctx.entity, ctx.holdTicks))
   		 .build());

		  // --- ПЕПЕЛ ПРЕИСПОДНЕЙ ---
		  SkillRegistry.register(new Skill.Builder("ash_ground", 217)
		      .name("Ashes of Hell")
		     .description("Ignite the ground itself with hellfire")
		     .race("demon")
		     .x(250).y(-400)
		     .maxLevel(15)
		     .upgradeCost(1)
		     .mana(50)
		     .cooldown(400)
    		    .color(0xFF991100)
		     .requires("gehenna_orb", 1)
		     .checked(true)
		     .tags("hellfire", "aoe", "trap")
		      .onUse(ctx -> {
		          AshGroundProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());

		SkillRegistry.register(new Skill.Builder("apocalypse", 218)
  		 .name("Apocalypse")
  		 .description("Hold to call down a storm of hellfire meteors from the sky")
  		 .race("demon")
  		 .x(250).y(-500)
  		 .maxLevel(5)
   		 .upgradeCost(20)
   		 .mana(0) // Маны при нажатии нет
   		 .cooldown(1200)
   		 .color(0xFF440000)
   		 .requires("ash_ground", 1)
   		 .checked(true)
    		 .tags("hellfire", "aoe", "ultimate", "overcharge_health") // ПЕРЕЗАРЯД: жрет ХП
		.overcharge(true)
  		 .holdTimer()
  		 .holdSpeedModifier(1.0f) // 100% замедление (стоит на месте)
   		 .manaPerTick(2) // Жрет 50 маны в тик (около 1000 в секунду)
   		 .damageCancelThreshold(0.2f) // Сбивает каст только если получили урон > 20% от макс ХП
   		 .onHold(ctx -> {
   		     ApocalypseProcedure.execute(ctx.world, ctx.entity, ctx.holdTicks);
  		  })
  		  .build());

		  // --- ПТИЦА АДСКОГО ПЛАМЕНИ ---
		  SkillRegistry.register(new Skill.Builder("hellfire_bird", 219)
		      .name("Hellfire Bird")
		      .description("Launch a homing phoenix that explodes on impact")
		      .race("demon")
		      .x(-200).y(-400)
		      .maxLevel(15)
		      .upgradeCost(10)
		      .mana(1200)
		      .cooldown(1400)
		      .color(0xFFFF8800)
		      .requires("hellfire_projectile", 3)
		      .checked(true)
		      .tags("hellfire", "projectile", "homing")
		      .onUse(ctx -> {
		          HellfireBirdProcedure.execute(ctx.world, ctx.entity);
		      })
		      .build());
		SkillRegistry.register(new Skill.Builder("demon_flight", 220)
			.name("Wings of Abyss")
			.description("Unlock the ability to fly")
			.race("demon")
			.x(0).y(200)
			.maxLevel(1)
			.upgradeCost(25)
			.passive(true)
			.color(0xFF3B0A57)
			.requires("demon_core", 1)
			.checked(true)
			.tags("fly", "unlock", "wings", "mastery")
			.build());

		SkillRegistry.register(new Skill.Builder("demon_wing_speed", 222)
			.name("Abyss Wings: Speed")
			.description("Improves boost speed")
			.race("demon")
			.x(-220).y(320)
			.maxLevel(20)
			.upgradeCost(2)
			.passive(true)
			.color(0xFFFF4500)
			.requires("demon_flight", 1)
			.checked(true)
			.tags("fly", "wings", "speed")
			.build());

		SkillRegistry.register(new Skill.Builder("demon_wing_stamina", 223)
			.name("Abyss Wings: Stamina")
			.description("Reduces boost energy cost")
			.race("demon")
			.x(-440).y(320)
			.maxLevel(50)
			.upgradeCost(1)
			.passive(true)
			.color(0xFF00FF88)
			.requires("demon_flight", 1)
			.checked(true)
			.tags("fly", "wings", "stamina")
			.build());

		SkillRegistry.register(new Skill.Builder("demon_wing_control", 224)
			.name("Abyss Wings: Control")
			.description("Improves maneuverability")
			.race("demon")
			.x(0).y(360)
			.maxLevel(15)
			.upgradeCost(3)
			.passive(true)
			.color(0xFF7AC5FF)
			.requires("demon_flight", 1)
			.checked(true)
			.tags("fly", "wings", "control")
			.build());

		SkillRegistry.register(new Skill.Builder("demon_wing_dive", 225)
			.name("Abyss Wings: Dive")
			.description("Improves dive acceleration")
			.race("demon")
			.x(220).y(320)
			.maxLevel(10)
			.upgradeCost(4)
			.passive(true)
			.color(0xFFFF2200)
			.requires("demon_flight", 1)
			.checked(true)
			.tags("fly", "wings", "dive")
			.build());

		SkillRegistry.register(new Skill.Builder("demon_wing_capacity", 226)
			.name("Abyss Wings: Capacity")
			.description("Increases maximum flight energy")
			.race("demon")
			.x(440).y(320)
			.maxLevel(30)
			.upgradeCost(2)
			.passive(true)
			.color(0xFFFFD700)
			.requires("demon_flight", 1)
			.checked(true)
			.tags("fly", "wings", "capacity")
			.build());
		SkillRegistry.register(new Skill.Builder("purple_orb", 500)
			.name("Dark Sphere")
			.description("Compress purple flame and release it as piercing projectiles")
			.race("demon")
			.x(300)
			.y(-200)
			.maxLevel(15)
			.upgradeCost(3)
			.mana(20)
			.cooldown(40)
			.color(0xAA00FF)
			.requires("hellfire_core", 1)
			.checked(true)
			.overcharge(true)
			.holdTimer()
			.maxHoldTicks(2000000000) // можно огромный, если хочешь держать долго
			.onHold(ctx -> PurpleOrbProcedure.executeHold(ctx.world, ctx.entity, ctx.holdTicks))
			.onRelease(ctx -> PurpleOrbProcedure.executeRelease(ctx.world, ctx.entity))
			.build());

		SkillRegistry.register(new Skill.Builder("kami_chigiri", 502)
			.name("Kami Chigiri")
			.description("A wide arc of black flame that incinerates enemies")
			.race("demon")
			.x(300)
			.y(-300)
			.maxLevel(15)
			.upgradeCost(4)
			.mana(50)
			.cooldown(80)
			.color(0x220022)
			.requires("purple_orb", 1)
			.checked(true)
			.overcharge(true)
			.holdTimer()
			.maxHoldTicks(40)
			.onRelease(ctx -> KamiChigiriProcedure.execute(ctx.world, ctx.entity, ctx.holdTicks))
			.build());

		SkillRegistry.register(new Skill.Builder("supernova", 503)
			.name("Supernova")
			.description("Rise up, charge a massive sphere and unleash a silent blast")
			.race("demon")
			.x(300)
			.y(-350)
			.maxLevel(10)
			.upgradeCost(8)
			.mana(100)
			.cooldown(300)
			.color(0x6600CC)
			.requires("kami_chigiri", 1)
			.checked(true)
			.tags("overcharge_mana_hp")
			.overcharge(true)
			.holdTimer()
			.maxHoldTicks(60)
			.holdSpeedModifier(1.0f)
			.onHold(ctx -> SupernovaProcedure.executeHold(ctx.world, ctx.entity, ctx.holdTicks))
			.onRelease(ctx -> SupernovaProcedure.executeRelease(ctx.world, ctx.entity, ctx.holdTicks))
			.build());

		SkillRegistry.register(new Skill.Builder("divine_thousand_cuts", 504)
			.name("Divine Thousand Cuts")
			.description("Dash through the enemy and make them explode with purple flame")
			.race("demon")
			.x(300)
			.y(-450)
			.maxLevel(15)
			.upgradeCost(4)
			.mana(35)
			.cooldown(60)
			.color(0x9900FF)
			.requires("eternal_smoldering", 1)
			.checked(true)
			.onUse(ctx -> DivineThousandCutsProcedure.execute(ctx.world, ctx.entity))
			.build());
		// ===== Giant =====

		// ===== Human =====

		// ===== Fairy =====
		SkillRegistry.register(new Skill.Builder("fairy_core", 301)
			.name("Fairy Core")
			.description("The source of fae power")
			.race("fairy")
			.x(0).y(0)
			.center(true)
			.maxLevel(1)
			.upgradeCost(0)
			.passive(true)
			.color(0xFF66FFCC)
			.checked(true)
			.tags("core")
			.build());

		SkillRegistry.register(new Skill.Builder("fairy_wing_mastery", 302)
			.name("Fae Wings")
			.description("Unlock wing upgrades for flight")
			.race("fairy")
			.x(0).y(240)
			.maxLevel(1)
			.upgradeCost(10)
			.passive(true)
			.color(0xFF66FFCC)
			.requires("fairy_core", 1)
			.checked(true)
			.tags("fly", "wings", "mastery")
			.build());

		SkillRegistry.register(new Skill.Builder("fairy_wing_speed", 303)
			.name("Fae Wings: Speed")
			.description("Improves boost speed")
			.race("fairy")
			.x(-220).y(340)
			.maxLevel(20)
			.upgradeCost(2)
			.passive(true)
			.color(0xFF44FF88)
			.requires("fairy_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "speed")
			.build());

		SkillRegistry.register(new Skill.Builder("fairy_wing_stamina", 304)
			.name("Fae Wings: Stamina")
			.description("Reduces boost energy cost")
			.race("fairy")
			.x(-440).y(340)
			.maxLevel(50)
			.upgradeCost(1)
			.passive(true)
			.color(0xFF86FAFF)
			.requires("fairy_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "stamina")
			.build());

		SkillRegistry.register(new Skill.Builder("fairy_wing_control", 305)
			.name("Fae Wings: Control")
			.description("Improves maneuverability")
			.race("fairy")
			.x(0).y(380)
			.maxLevel(15)
			.upgradeCost(3)
			.passive(true)
			.color(0xFF7ACBFF)
			.requires("fairy_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "control")
			.build());

		SkillRegistry.register(new Skill.Builder("fairy_wing_dive", 306)
			.name("Fae Wings: Dive")
			.description("Improves dive acceleration")
			.race("fairy")
			.x(220).y(340)
			.maxLevel(10)
			.upgradeCost(4)
			.passive(true)
			.color(0xFF66FFCC)
			.requires("fairy_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "dive")
			.build());

		SkillRegistry.register(new Skill.Builder("fairy_wing_capacity", 307)
			.name("Fae Wings: Capacity")
			.description("Increases maximum flight energy")
			.race("fairy")
			.x(440).y(340)
			.maxLevel(30)
			.upgradeCost(2)
			.passive(true)
			.color(0xFFFFD700)
			.requires("fairy_wing_mastery", 1)
			.checked(true)
			.tags("fly", "wings", "capacity")
			.build());
		
	}
}