package net.mcreator.sins.skills;

import net.mcreator.sins.skills.fairy.FairySkillProcedures;

public final class SinsSkillInitFairy {
    private static boolean DONE = false;

    private SinsSkillInitFairy() {}

    public static void register() {
        if (DONE) return;
        DONE = true;

        SkillRegistry.register(new Skill.Builder("fairy_drevesword_shift_form", 310)
            .name("Drevesword: Shift Form")
            .description("Switch Drevesword between Normal and Multiplication forms")
            .race("fairy")
            .x(0).y(-120)
            .maxLevel(1)
            .upgradeCost(3)
            .mana(50)
            .cooldown(60)
            .color(0xFFEECCFF)
            .requires("fairy_core", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_drevesword_only")
            .onUse(ctx -> {
                if (ctx.entity instanceof net.minecraft.world.entity.player.Player p) {
                    FairySkillProcedures.weaponShiftForm(p);
                }
            })
            .build());

        SkillRegistry.register(new Skill.Builder("fairy_drevesword_throw", 320)
            .name("Drevesword: Throw")
            .description("Throw Drevesword from current weapon position")
            .race("fairy")
            .x(220).y(-40)
            .maxLevel(1).upgradeCost(5).mana(70).cooldown(40)
            .color(0xFF66FF99)
            .requires("fairy_core", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_drevesword_only")
            .onUse(ctx -> {
                if (ctx.entity instanceof net.minecraft.world.entity.player.Player p) {
                    FairySkillProcedures.weaponThrow(p);
                }
            })
            .build());

        SkillRegistry.register(new Skill.Builder("fairy_drevesword_pierce", 321)
            .name("Drevesword: Pierce")
            .description("Pierce from current weapon position")
            .race("fairy")
            .x(340).y(-40)
            .maxLevel(1).upgradeCost(8).mana(95).cooldown(55)
            .color(0xFFFF9F6B)
            .requires("fairy_drevesword_throw", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_drevesword_only")
            .onUse(ctx -> {
                if (ctx.entity instanceof net.minecraft.world.entity.player.Player p) {
                    FairySkillProcedures.weaponPierce(p);
                }
            })
            .build());

        SkillRegistry.register(new Skill.Builder("fairy_drevesword_front", 322)
            .name("Drevesword: Front")
            .description("0.3s windup then 0.3s dash")
            .race("fairy")
            .x(220).y(90)
            .maxLevel(1).upgradeCost(6).mana(85).cooldown(45)
            .color(0xFF77FFAA)
            .requires("fairy_drevesword_throw", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_drevesword_only")
            .onUse(ctx -> {
                if (ctx.entity instanceof net.minecraft.world.entity.player.Player p) {
                    FairySkillProcedures.weaponFront(p);
                }
            })
            .build());

        SkillRegistry.register(new Skill.Builder("fairy_drevesword_follow", 323)
            .name("Drevesword: Follow")
            .description("Lock target (non-damaging command)")
            .race("fairy")
            .x(340).y(90)
            .maxLevel(1).upgradeCost(7).mana(40).cooldown(12)
            .color(0xFFAAFFCC)
            .requires("fairy_drevesword_front", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_drevesword_only")
            .onUse(ctx -> {
                if (ctx.entity instanceof net.minecraft.world.entity.player.Player p) {
                    FairySkillProcedures.weaponFollow(p);
                }
            })
            .build());

        SkillRegistry.register(new Skill.Builder("fairy_drevesword_defence", 324)
            .name("Drevesword: Defence")
            .description("Deflect and zone control")
            .race("fairy")
            .x(460).y(90)
            .maxLevel(1).upgradeCost(6).mana(55).cooldown(40)
            .color(0xFF8FFFD0)
            .requires("fairy_drevesword_throw", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_drevesword_only")
            .onUse(ctx -> {
                if (ctx.entity instanceof net.minecraft.world.entity.player.Player p) {
                    FairySkillProcedures.weaponDefence(p);
                }
            })
            .build());

        SkillRegistry.register(new Skill.Builder("fairy_drevesword_return", 309)
            .name("Drevesword: Return")
            .description("Force return to owner")
            .race("fairy")
            .x(0).y(-40)
            .maxLevel(1)
            .upgradeCost(1)
            .mana(10)
            .cooldown(8)
            .color(0xFFE6E6E6)
            .requires("fairy_core", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_drevesword_only")
            .onUse(ctx -> {
                if (ctx.entity instanceof net.minecraft.world.entity.player.Player p) {
                    FairySkillProcedures.weaponReturn(p);
                }
            })
            .build());

        SkillRegistry.register(new Skill.Builder("fairy_chastiefol_throw", 330)
            .name("Chastiefol: Throw")
            .description("Locked branch in first iteration")
            .race("fairy")
            .x(-220).y(-40)
            .maxLevel(1).upgradeCost(5).mana(70).cooldown(40)
            .color(0xFF66CCFF)
            .requires("fairy_core", 1)
            .checked(true)
            .tags("fairy_phase_2", "fairy_weapon_chastiefol")
            .onUse(ctx -> {
            })
            .build());
    }
}
