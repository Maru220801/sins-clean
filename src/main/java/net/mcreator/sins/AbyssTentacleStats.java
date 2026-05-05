package net.mcreator.sins;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.world.entity.player.Player;

public final class AbyssTentacleStats {
    private AbyssTentacleStats() {}

    public static int getStage(Player player) {
        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        return (int) v.DmStage;
    }

    public static double getMagicPower(Player player) {
        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        return v.MagicPower;
    }

    public static double getPower(Player player) {
        return getStage(player) * 1.5 + getMagicPower(player) * 0.25;
    }

public static int getTentacleCount(Player player) {
    int stage = getStage(player);
    double mp = getMagicPower(player);

    int base = switch (stage) {
        case 1 -> 4;
        case 2 -> 9;
        case 3 -> 15;
        case 4 -> 20;
        default -> 4;
    };

    int bonus = (int) Math.floor(mp / 20.0);
    return Math.max(4, Math.min(25, base + bonus));
}

    public static double getTentacleMaxHp(Player player) {
        return 18.0 + getPower(player) * 2.2;
    }

    public static float getBaseDamage(Player player) {
        return (float) (8.0 + getPower(player) * 0.35);
    }

    public static float getStrikeDamage(Player player) {
        return (float) (12.0 + getPower(player) * 0.55);
    }

    public static float getImpaleDamage(Player player) {
        return (float) (6.0 + getPower(player) * 0.45);
    }

    public static float getWhirlwindDamage(Player player) {
        return (float) (4.0 + getPower(player) * 0.22);
    }

    public static float getSlamDamage(Player player) {
        return (float) (18.0 + getPower(player) * 0.90);
    }

    public static float getGrabThrowDamage(Player player) {
        return (float) (5.0 + getPower(player) * 0.30);
    }

    public static float getRange(Player player) {
        return (float) (12.0 + getPower(player) * 0.08);
    }

    public static float getWalkRange(Player player) {
        return (float) (7.0 + getPower(player) * 0.05);
    }

    public static float getWalkTolerance(Player player) {
        return (float) (10.0 + getPower(player) * 0.08);
    }

    public static double getWalkSpeed(Player player) {
        return 0.10 + getPower(player) * 0.01;
    }

    public static double getExtraGravityComp(Player player) {
        return 0.08 + getPower(player) * 0.002;
    }

    public static int getMaxAttackers(Player player, boolean walkMode) {
        if (!walkMode) {
            return Math.min(getTentacleCount(player), 8);
        }
        return Math.min(4, getTentacleCount(player));
    }

    public static int getShieldResistanceAmplifier(Player player) {
        return Math.min(4, Math.max(1, getStage(player) / 2));
    }

    public static double getPhotonScale(Player player) {
        return 1.0 + getPower(player) * 0.03;
    }

    public static int getWhirlwindVisualScale(Player player) {
        return Math.min(4, Math.max(1, getStage(player)));
    }
}