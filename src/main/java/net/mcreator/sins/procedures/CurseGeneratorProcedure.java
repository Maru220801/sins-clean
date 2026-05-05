package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.server.level.ServerPlayer;
import java.util.*;

public class CurseGeneratorProcedure {

    private static final Random RANDOM = new Random();

    private static final int TOTAL_CURSES    = 8;
    private static final int TOTAL_BLESSINGS = 8;
    private static final int TOTAL_NEUTRALS  = 2;

    // Конфликты: Curse ID -> Blessing ID
    private static final Map<Integer, Integer> CURSE_BLESSING_CONFLICTS = Map.of(
        1, 1,  // Слабость Силы <-> Врождённая Сила
        2, 2,  // Слабость Ловкости <-> Врождённая Ловкость
        3, 3,  // Слабость Стойкости <-> Врождённая Стойкость
        4, 4,  // Слабость Магии <-> Врождённая Магия
        5, 5   // Слабость Живучести <-> Врождённая Живучесть
    );

    // ═══════════════════════════════════════════════════════════════
    // ШАНСЫ (как в каноне - редкие особенности)
    // ═══════════════════════════════════════════════════════════════
    
    private static final double CHANCE_CURSE = 0.10;           // 10% на проклятие
    private static final double CHANCE_SECOND_CURSE = 0.10;    // 10% на второе (= 1% общий)
    
    private static final double CHANCE_BLESSING = 0.08;        // 8% на благословение
    private static final double CHANCE_SECOND_BLESSING = 0.06; // 6% на второе (= 0.48% общий)
    
    private static final double CHANCE_NEUTRAL = 0.05;         // 5% на нейтральную

    // ═══════════════════════════════════════════════════════════════
    // ГЛАВНЫЙ МЕТОД ГЕНЕРАЦИИ
    // ═══════════════════════════════════════════════════════════════

    public static void generate(ServerPlayer player) {
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        if (!vars.CursesGenerated) {
            // Сбрасываем всё
            vars.Curse1 = vars.Curse2 = vars.Curse3 = vars.Curse4 = vars.Curse5 = 0;
            vars.Blessing1 = vars.Blessing2 = vars.Blessing3 = vars.Blessing4 = vars.Blessing5 = 0;
            vars.Neutral1 = vars.Neutral2 = 0;
            // НЕ трогаем Commandment и Grace - они только через команду/квест

            List<Integer> curses = new ArrayList<>();
            List<Integer> blessings = new ArrayList<>();
            List<Integer> neutrals = new ArrayList<>();

            // ─── ПРОКЛЯТИЯ (10% шанс) ───
            if (RANDOM.nextDouble() < CHANCE_CURSE) {
                curses.add(getRandomCurse(curses));
                
                // 10% шанс на второе (итого ~1% на два проклятия)
                if (RANDOM.nextDouble() < CHANCE_SECOND_CURSE) {
                    Integer second = getRandomCurseWithConflicts(curses);
                    if (second != null) curses.add(second);
                }
            }

            // ─── БЛАГОСЛОВЕНИЯ (8% шанс) ───
            Set<Integer> blockedBlessings = new HashSet<>();
            for (int curse : curses) {
                if (CURSE_BLESSING_CONFLICTS.containsKey(curse)) {
                    blockedBlessings.add(CURSE_BLESSING_CONFLICTS.get(curse));
                }
            }

            if (RANDOM.nextDouble() < CHANCE_BLESSING) {
                Integer blessing = getRandomBlessingExcluding(blessings, blockedBlessings);
                if (blessing != null) {
                    blessings.add(blessing);
                    
                    // 6% шанс на второе (итого ~0.5% на два благословения)
                    if (RANDOM.nextDouble() < CHANCE_SECOND_BLESSING) {
                        Integer second = getRandomBlessingExcluding(blessings, blockedBlessings);
                        if (second != null) blessings.add(second);
                    }
                }
            }

            // ─── НЕЙТРАЛЬНЫЕ (5% шанс) ───
            if (RANDOM.nextDouble() < CHANCE_NEUTRAL) {
                neutrals.add(1 + RANDOM.nextInt(TOTAL_NEUTRALS));
            }

            // ─── ЗАПИСЫВАЕМ В ПЕРЕМЕННЫЕ ───
            if (curses.size() > 0) vars.Curse1 = curses.get(0);
            if (curses.size() > 1) vars.Curse2 = curses.get(1);

            if (blessings.size() > 0) vars.Blessing1 = blessings.get(0);
            if (blessings.size() > 1) vars.Blessing2 = blessings.get(1);

            if (neutrals.size() > 0) vars.Neutral1 = neutrals.get(0);

            vars.CursesGenerated = true;
            vars.markSyncDirty();
            player.setData(SinsModVariables.PLAYER_VARIABLES, vars);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // ПЕРЕГЕНЕРАЦИЯ (для команды /sins randomcurses)
    // ═══════════════════════════════════════════════════════════════

    public static void regenerate(ServerPlayer player) {
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        vars.CursesGenerated = false;
        vars.markSyncDirty();
        player.setData(SinsModVariables.PLAYER_VARIABLES, vars);
        generate(player);
    }

    // ═══════════════════════════════════════════════════════════════
    // ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ
    // ═══════════════════════════════════════════════════════════════

    private static int getRandomCurse(List<Integer> existing) {
        int id;
        int attempts = 0;
        do {
            id = 1 + RANDOM.nextInt(TOTAL_CURSES);
            attempts++;
        } while (existing.contains(id) && attempts < 20);
        return id;
    }

    private static Integer getRandomCurseWithConflicts(List<Integer> existing) {
        // Giant's Body (7) и Fragile Body (8) конфликтуют
        Set<Integer> blocked = new HashSet<>(existing);
        if (existing.contains(7)) blocked.add(8);
        if (existing.contains(8)) blocked.add(7);

        List<Integer> available = new ArrayList<>();
        for (int i = 1; i <= TOTAL_CURSES; i++) {
            if (!blocked.contains(i)) available.add(i);
        }

        if (available.isEmpty()) return null;
        return available.get(RANDOM.nextInt(available.size()));
    }

    private static Integer getRandomBlessingExcluding(List<Integer> existing, Set<Integer> blocked) {
        List<Integer> available = new ArrayList<>();
        for (int i = 1; i <= TOTAL_BLESSINGS; i++) {
            if (!existing.contains(i) && !blocked.contains(i)) {
                available.add(i);
            }
        }

        if (available.isEmpty()) return null;
        return available.get(RANDOM.nextInt(available.size()));
    }

    // ═══════════════════════════════════════════════════════════════
    // ПОЛУЧЕНИЕ НАЗВАНИЙ
    // ═══════════════════════════════════════════════════════════════

    public static String getCurseName(int id) {
        return switch (id) {
            case 1 -> "Weakness of Strength";
            case 2 -> "Weakness of Agility";
            case 3 -> "Weakness of Fortitude";
            case 4 -> "Weakness of Magic";
            case 5 -> "Weakness of Vitality";
            case 6 -> "Hungry Gambit";
            case 7 -> "Giant's Body";
            case 8 -> "Fragile Body";
            default -> "Unknown Curse";
        };
    }

    public static String getBlessingName(int id) {
        return switch (id) {
            case 1 -> "Innate Strength";
            case 2 -> "Innate Agility";
            case 3 -> "Innate Fortitude";
            case 4 -> "Innate Magic";
            case 5 -> "Innate Vitality";
            case 6 -> "Mana Flow";
            case 7 -> "Talent";
            case 8 -> "Lunar Zenith";
            default -> "Unknown Blessing";
        };
    }

    public static String getNeutralName(int id) {
        return switch (id) {
            case 1 -> "Heavy Hand";
            case 2 -> "Light Hand";
            default -> "Unknown Neutral";
        };
    }

    public static String getCommandmentName(int id) {
        return switch (id) {
            case 1 -> "Piety";
            case 2 -> "Love";
            case 3 -> "Faith";
            case 4 -> "Truth";
            case 5 -> "Pacifism";
            case 6 -> "Selflessness";
            case 7 -> "Temperance";
            case 8 -> "Chastity";
            case 9 -> "Patience";
            case 10 -> "Repose";
            default -> "Unknown Commandment";
        };
    }

    public static String getGraceName(int id) {
        return switch (id) {
            case 1 -> "Tornado";
            case 2 -> "Ocean";
            case 3 -> "Flash";
            case 4 -> "Sunshine";
            default -> "Unknown Grace";
        };
    }
}