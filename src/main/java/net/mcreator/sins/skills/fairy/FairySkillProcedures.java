package net.mcreator.sins.skills.fairy;

import net.minecraft.world.entity.player.Player;

public final class FairySkillProcedures {
    private FairySkillProcedures() {}

    // spear* — основной API (используется в SinsSkillInitFairy)
    public static void spearThrow(Player p)   { FairySpearController.commandThrow(p); }
    public static void spearPierce(Player p)  { FairySpearController.commandPierce(p); }
    public static void spearFront(Player p)   { FairySpearController.commandFront(p); }
    public static void spearDefence(Player p) { FairySpearController.commandDefence(p); }
    public static void spearFollow(Player p)  { FairySpearController.commandFollow(p); }
    public static void spearReturn(Player p)  { FairySpearController.commandReturn(p); }
    public static void spearShiftForm(Player p) { FairySpearController.commandShiftForm(p); }
    public static void spearSpin(Player p)    { FairySpearController.commandShiftForm(p); }
    public static void spearSpinForm(Player p){ FairySpearController.commandShiftForm(p); }
    public static void spearDash(Player p)    { FairySpearController.commandFront(p); }

    // weapon* алиасы
    public static void weaponThrow(Player p) { spearThrow(p); }
    public static void weaponPierce(Player p) { spearPierce(p); }
    public static void weaponFront(Player p) { spearFront(p); }
    public static void weaponDefence(Player p) { spearDefence(p); }
    public static void weaponFollow(Player p) { spearFollow(p); }
    public static void weaponReturn(Player p) { spearReturn(p); }
    public static void weaponShiftForm(Player p) { spearShiftForm(p); }

    public static void heartReading(Player p) {}
}
