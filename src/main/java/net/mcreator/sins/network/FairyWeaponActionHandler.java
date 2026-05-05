package net.mcreator.sins.network;

import net.mcreator.sins.skills.fairy.FairySpearController;
import net.mcreator.sins.skills.fairy.FairyWeaponSystem;
import net.minecraft.server.level.ServerPlayer;

public final class FairyWeaponActionHandler {
    private FairyWeaponActionHandler() {}

    public static void handle(FairyWeaponActionC2SPayload msg, ServerPlayer player) {
        if (player == null || msg == null) return;
        FairyWeaponSystem.initIfNeeded(player);

        String action = msg.action();
        switch (action) {
            case "claim_sapling"    -> FairyWeaponSystem.claimSapling(player);
            case "grow_sprout"      -> FairyWeaponSystem.growSprout(player, 500);
            case "level_up_weapon"  -> FairyWeaponSystem.levelUpWeapon(player);
            case "activate_relic"   -> FairyWeaponSystem.activateRelic(player);
            case "awaken_true"      -> FairyWeaponSystem.trueAwaken(player);
            case "awaken_enhanced"  -> FairyWeaponSystem.enhancedAwaken(player);
            case "lose_sprout"      -> FairyWeaponSystem.loseSproutReset(player);

            case "spear_throw"      -> FairySpearController.commandThrow(player);
            case "spear_pierce"     -> FairySpearController.commandPierce(player);
            case "spear_front"      -> FairySpearController.commandFront(player);
            case "spear_defence"    -> FairySpearController.commandDefence(player);
            case "spear_follow"     -> FairySpearController.commandFollow(player);
            case "spear_return"     -> FairySpearController.commandReturn(player);
            case "shift_form"       -> FairySpearController.commandShiftForm(player);

            default -> {}
        }
    }
}
