package net.mcreator.sins.skills;

import net.mcreator.sins.skills.fairy.FairyWeaponSystem;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SkillRegistry {
    private static final Map<Integer, Skill> BY_ID = new LinkedHashMap<>();
    private static final Map<String, Skill> BY_STRING_ID = new LinkedHashMap<>();

    private SkillRegistry() {}

    public static void register(Skill skill) {
        if (skill == null) throw new IllegalArgumentException("skill is null");
        if (BY_ID.containsKey(skill.id())) {
            throw new IllegalStateException("Duplicate skill id: " + skill.id());
        }
        if (BY_STRING_ID.containsKey(skill.stringId())) {
            throw new IllegalStateException("Duplicate skill stringId: " + skill.stringId());
        }

        BY_ID.put(skill.id(), skill);
        BY_STRING_ID.put(skill.stringId(), skill);
    }

    public static Skill getById(int id) {
        return BY_ID.get(id);
    }

    public static Skill getByStringId(String id) {
        return BY_STRING_ID.get(id);
    }

    public static String getNameById(int id) {
        Skill s = getById(id);
        return s != null ? s.name() : "None";
    }

    public static List<Skill> getSkillsForRace(String race) {
        List<Skill> out = new ArrayList<>();
        for (Skill s : BY_STRING_ID.values()) {
            if ("any".equals(s.race()) || s.race().equals(race)) {
                out.add(s);
            }
        }
        out.sort((a, b) -> Integer.compare(a.id(), b.id()));
        return out;
    }

    public static List<Skill> getSkillsForPlayer(Player player) {
        if (player == null) return Collections.emptyList();

        String race = "human";
        var v = player.getData(net.mcreator.sins.network.SinsModVariables.PLAYER_VARIABLES);
        if (v.Grace >= 1 || v.Godless >= 1) race = "god";
        else if (v.Demon >= 1) race = "demon";
        else if (v.Giant >= 1) race = "giant";
        else if (v.Fairy >= 1) race = "fairy";

        List<Skill> out = new ArrayList<>();
        for (Skill s : BY_STRING_ID.values()) {
            if (!"any".equals(s.race()) && !s.race().equals(race)) continue;
            if ("fairy".equals(race) && !FairyWeaponSystem.canUseSkill(player, s.tags())) continue;
            out.add(s);
        }

        out.sort((a, b) -> Integer.compare(a.id(), b.id()));
        return out;
    }

    public static List<Skill> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(BY_ID.values()));
    }

    public static void clear() {
        BY_ID.clear();
        BY_STRING_ID.clear();
    }
}