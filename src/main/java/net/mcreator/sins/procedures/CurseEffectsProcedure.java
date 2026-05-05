package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;

public class CurseEffectsProcedure {

    // ═══════════════════════════════════════════════════════════════
    // RESOURCE LOCATION IDs
    // ═══════════════════════════════════════════════════════════════
    
    // Проклятия
    private static final ResourceLocation CURSE_STRENGTH_ID = ResourceLocation.fromNamespaceAndPath("sins", "curse_strength");
    private static final ResourceLocation CURSE_SPEED_ID = ResourceLocation.fromNamespaceAndPath("sins", "curse_speed");
    private static final ResourceLocation CURSE_DEFENSE_ID = ResourceLocation.fromNamespaceAndPath("sins", "curse_defense");
    private static final ResourceLocation CURSE_HP_ID = ResourceLocation.fromNamespaceAndPath("sins", "curse_hp");
    
    // Благословения
    private static final ResourceLocation BLESSING_STRENGTH_ID = ResourceLocation.fromNamespaceAndPath("sins", "blessing_strength");
    private static final ResourceLocation BLESSING_SPEED_ID = ResourceLocation.fromNamespaceAndPath("sins", "blessing_speed");
    private static final ResourceLocation BLESSING_DEFENSE_ID = ResourceLocation.fromNamespaceAndPath("sins", "blessing_defense");
    private static final ResourceLocation BLESSING_HP_ID = ResourceLocation.fromNamespaceAndPath("sins", "blessing_hp");

    // Giant's Body (проклятие, не раса!)
    private static final ResourceLocation GIANT_BODY_HP_ID = ResourceLocation.fromNamespaceAndPath("sins", "giant_body_hp");
    private static final ResourceLocation GIANT_BODY_STR_ID = ResourceLocation.fromNamespaceAndPath("sins", "giant_body_str");
    private static final ResourceLocation GIANT_BODY_SPEED_ID = ResourceLocation.fromNamespaceAndPath("sins", "giant_body_speed");

    // Fragile Body
    private static final ResourceLocation FRAGILE_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath("sins", "fragile_damage");
    private static final ResourceLocation FRAGILE_AS_ID = ResourceLocation.fromNamespaceAndPath("sins", "fragile_as");
    private static final ResourceLocation FRAGILE_HP_ID = ResourceLocation.fromNamespaceAndPath("sins", "fragile_hp");

    // Нейтральные
    private static final ResourceLocation NEUTRAL_HEAVY_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath("sins", "neutral_heavy_damage");
    private static final ResourceLocation NEUTRAL_HEAVY_AS_ID = ResourceLocation.fromNamespaceAndPath("sins", "neutral_heavy_as");
    private static final ResourceLocation NEUTRAL_LIGHT_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath("sins", "neutral_light_damage");
    private static final ResourceLocation NEUTRAL_LIGHT_AS_ID = ResourceLocation.fromNamespaceAndPath("sins", "neutral_light_as");

    // Hungry Gambit
    private static final ResourceLocation HUNGRY_GAMBIT_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath("sins", "hungry_gambit_damage");
    private static final ResourceLocation HUNGRY_GAMBIT_SPEED_ID = ResourceLocation.fromNamespaceAndPath("sins", "hungry_gambit_speed");
    private static final ResourceLocation HUNGRY_GAMBIT_AS_ID = ResourceLocation.fromNamespaceAndPath("sins", "hungry_gambit_as");

    // ЗАПОВЕДИ (Commandments) - +150% ко всем статам
    private static final ResourceLocation COMMANDMENT_HP_ID = ResourceLocation.fromNamespaceAndPath("sins", "commandment_hp");
    private static final ResourceLocation COMMANDMENT_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath("sins", "commandment_damage");
    private static final ResourceLocation COMMANDMENT_SPEED_ID = ResourceLocation.fromNamespaceAndPath("sins", "commandment_speed");
    private static final ResourceLocation COMMANDMENT_ARMOR_ID = ResourceLocation.fromNamespaceAndPath("sins", "commandment_armor");
    private static final ResourceLocation COMMANDMENT_AS_ID = ResourceLocation.fromNamespaceAndPath("sins", "commandment_as");

    // МИЛОСТИ (Graces) - +200% ко всем статам
    private static final ResourceLocation GRACE_HP_ID = ResourceLocation.fromNamespaceAndPath("sins", "grace_hp");
    private static final ResourceLocation GRACE_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath("sins", "grace_damage");
    private static final ResourceLocation GRACE_SPEED_ID = ResourceLocation.fromNamespaceAndPath("sins", "grace_speed");
    private static final ResourceLocation GRACE_ARMOR_ID = ResourceLocation.fromNamespaceAndPath("sins", "grace_armor");
    private static final ResourceLocation GRACE_AS_ID = ResourceLocation.fromNamespaceAndPath("sins", "grace_as");

    // Lunar Zenith (Лунный Зенит)
    private static final ResourceLocation LUNAR_ZENITH_HP_ID = ResourceLocation.fromNamespaceAndPath("sins", "lunar_zenith_hp");
    private static final ResourceLocation LUNAR_ZENITH_DAMAGE_ID = ResourceLocation.fromNamespaceAndPath("sins", "lunar_zenith_damage");
    private static final ResourceLocation LUNAR_ZENITH_SPEED_ID = ResourceLocation.fromNamespaceAndPath("sins", "lunar_zenith_speed");
    private static final ResourceLocation LUNAR_ZENITH_ARMOR_ID = ResourceLocation.fromNamespaceAndPath("sins", "lunar_zenith_armor");
    private static final ResourceLocation LUNAR_ZENITH_AS_ID = ResourceLocation.fromNamespaceAndPath("sins", "lunar_zenith_as");

    // ═══════════════════════════════════════════════════════════════
    // ГЛАВНЫЙ МЕТОД - применяет все эффекты
    // ═══════════════════════════════════════════════════════════════
    
    public static void applyAllCurseEffects(ServerPlayer player) {
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        // Сначала удаляем все старые модификаторы
        removeAllModifiers(player);

        // Сбрасываем тип тела от проклятий (НЕ расу!)
        vars.BodyType = 0;  // 0 = Normal, 1 = Giant's Body, 2 = Fragile Body

        // Применяем проклятия
        double[] curses = {vars.Curse1, vars.Curse2, vars.Curse3, vars.Curse4, vars.Curse5};
        for (double curseId : curses) {
            if (curseId > 0) {
                applyCurse(player, (int) curseId, vars);
            }
        }

        // Применяем благословения
        double[] blessings = {vars.Blessing1, vars.Blessing2, vars.Blessing3, vars.Blessing4, vars.Blessing5};
        for (double blessingId : blessings) {
            if (blessingId > 0) {
                applyBlessing(player, (int) blessingId, vars);
            }
        }

        // Применяем нейтральные
        double[] neutrals = {vars.Neutral1, vars.Neutral2};
        for (double neutralId : neutrals) {
            if (neutralId > 0) {
                applyNeutral(player, (int) neutralId);
            }
        }

        // Применяем Заповедь (если есть)
        if (vars.Commandment > 0) {
            applyCommandment(player, (int) vars.Commandment);
        }

        // Применяем Милость (если есть)
        if (vars.Grace > 0) {
            applyGrace(player, (int) vars.Grace);
        }

        // Синхронизируем
        vars.markSyncDirty();
        player.setData(SinsModVariables.PLAYER_VARIABLES, vars);
        
        // Обновляем здоровье если нужно
        if (player.getHealth() > player.getMaxHealth()) {
            player.setHealth(player.getMaxHealth());
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // УДАЛЕНИЕ ВСЕХ МОДИФИКАТОРОВ
    // ═══════════════════════════════════════════════════════════════
    
    private static void removeAllModifiers(ServerPlayer player) {
        ResourceLocation[] allIDs = {
            // Проклятия
            CURSE_STRENGTH_ID, CURSE_SPEED_ID, CURSE_DEFENSE_ID, CURSE_HP_ID,
            // Благословения
            BLESSING_STRENGTH_ID, BLESSING_SPEED_ID, BLESSING_DEFENSE_ID, BLESSING_HP_ID,
            // Giant's Body (проклятие)
            GIANT_BODY_HP_ID, GIANT_BODY_STR_ID, GIANT_BODY_SPEED_ID,
            // Fragile Body
            FRAGILE_DAMAGE_ID, FRAGILE_AS_ID, FRAGILE_HP_ID,
            // Нейтральные
            NEUTRAL_HEAVY_DAMAGE_ID, NEUTRAL_HEAVY_AS_ID,
            NEUTRAL_LIGHT_DAMAGE_ID, NEUTRAL_LIGHT_AS_ID,
            // Hungry Gambit
            HUNGRY_GAMBIT_DAMAGE_ID, HUNGRY_GAMBIT_SPEED_ID, HUNGRY_GAMBIT_AS_ID,
            // Заповеди
            COMMANDMENT_HP_ID, COMMANDMENT_DAMAGE_ID, COMMANDMENT_SPEED_ID, 
            COMMANDMENT_ARMOR_ID, COMMANDMENT_AS_ID,
            // Милости
            GRACE_HP_ID, GRACE_DAMAGE_ID, GRACE_SPEED_ID, GRACE_ARMOR_ID, GRACE_AS_ID,
            // Lunar Zenith
            LUNAR_ZENITH_HP_ID, LUNAR_ZENITH_DAMAGE_ID, LUNAR_ZENITH_SPEED_ID, 
            LUNAR_ZENITH_ARMOR_ID, LUNAR_ZENITH_AS_ID
        };

        AttributeInstance healthAttr = player.getAttribute(Attributes.MAX_HEALTH);
        AttributeInstance speedAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        AttributeInstance damageAttr = player.getAttribute(Attributes.ATTACK_DAMAGE);
        AttributeInstance armorAttr = player.getAttribute(Attributes.ARMOR);
        AttributeInstance attackSpeedAttr = player.getAttribute(Attributes.ATTACK_SPEED);

        for (ResourceLocation id : allIDs) {
            if (healthAttr != null) healthAttr.removeModifier(id);
            if (speedAttr != null) speedAttr.removeModifier(id);
            if (damageAttr != null) damageAttr.removeModifier(id);
            if (armorAttr != null) armorAttr.removeModifier(id);
            if (attackSpeedAttr != null) attackSpeedAttr.removeModifier(id);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // ЗАПОВЕДИ (COMMANDMENTS) - +150% ко всем статам
    // ═══════════════════════════════════════════════════════════════
    
    private static void applyCommandment(ServerPlayer player, int id) {
        if (id >= 1 && id <= 10) {
            addModifier(player, Attributes.MAX_HEALTH, COMMANDMENT_HP_ID, 1.5,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.ATTACK_DAMAGE, COMMANDMENT_DAMAGE_ID, 1.5,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.MOVEMENT_SPEED, COMMANDMENT_SPEED_ID, 1.5,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.ARMOR, COMMANDMENT_ARMOR_ID, 1.5,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.ATTACK_SPEED, COMMANDMENT_AS_ID, 1.5,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // МИЛОСТИ (GRACES) - +200% ко всем статам
    // ═══════════════════════════════════════════════════════════════
    
    private static void applyGrace(ServerPlayer player, int id) {
        if (id >= 1 && id <= 4) {
            addModifier(player, Attributes.MAX_HEALTH, GRACE_HP_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.ATTACK_DAMAGE, GRACE_DAMAGE_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.MOVEMENT_SPEED, GRACE_SPEED_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.ARMOR, GRACE_ARMOR_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(player, Attributes.ATTACK_SPEED, GRACE_AS_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // ПРИМЕНЕНИЕ ПРОКЛЯТИЙ
    // ═══════════════════════════════════════════════════════════════
    
    private static void applyCurse(ServerPlayer player, int id, SinsModVariables.PlayerVariables vars) {
        switch (id) {
            case 1 -> { // Слабость Силы: -20% Strength
                addModifier(player, Attributes.ATTACK_DAMAGE, CURSE_STRENGTH_ID, -0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 2 -> { // Слабость Ловкости: -20% Speed
                addModifier(player, Attributes.MOVEMENT_SPEED, CURSE_SPEED_ID, -0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 3 -> { // Слабость Стойкости: -20% Defense
                addModifier(player, Attributes.ARMOR, CURSE_DEFENSE_ID, -0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 4 -> { // Слабость Магии: -20% Mana (через переменные)
                // Обрабатывается через систему маны
            }
            case 5 -> { // Слабость Живучести: -20% HP
                addModifier(player, Attributes.MAX_HEALTH, CURSE_HP_ID, -0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 6 -> { // Голодный Азарт: эффект в tick-хендлере
                // applyHungryGambit() вызывается каждый тик
            }
            case 7 -> { // Тело Гиганта (ПРОКЛЯТИЕ, не раса!): +70% HP, +30% Str, -40% Speed
                vars.BodyType = 1;  // Тип тела от проклятия
                addModifier(player, Attributes.MAX_HEALTH, GIANT_BODY_HP_ID, 0.7,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                addModifier(player, Attributes.ATTACK_DAMAGE, GIANT_BODY_STR_ID, 0.3,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                addModifier(player, Attributes.MOVEMENT_SPEED, GIANT_BODY_SPEED_ID, -0.4,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 8 -> { // Хрупкое Тело: +30% damage, +30% AS, -50% HP
                vars.BodyType = 2;  // Тип тела от проклятия
                addModifier(player, Attributes.ATTACK_DAMAGE, FRAGILE_DAMAGE_ID, 0.3,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                addModifier(player, Attributes.ATTACK_SPEED, FRAGILE_AS_ID, 0.3,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                addModifier(player, Attributes.MAX_HEALTH, FRAGILE_HP_ID, -0.5,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // ПРИМЕНЕНИЕ БЛАГОСЛОВЕНИЙ
    // ═══════════════════════════════════════════════════════════════
    
    private static void applyBlessing(ServerPlayer player, int id, SinsModVariables.PlayerVariables vars) {
        switch (id) {
            case 1 -> { // Врождённая Сила: +20% Strength
                addModifier(player, Attributes.ATTACK_DAMAGE, BLESSING_STRENGTH_ID, 0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 2 -> { // Врождённая Ловкость: +20% Speed
                addModifier(player, Attributes.MOVEMENT_SPEED, BLESSING_SPEED_ID, 0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 3 -> { // Врождённая Стойкость: +20% Defense
                addModifier(player, Attributes.ARMOR, BLESSING_DEFENSE_ID, 0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 4 -> { // Врождённая Магия: +20% Mana (через переменные)
                // Обрабатывается через систему маны
            }
            case 5 -> { // Врождённая Живучесть: +20% HP
                addModifier(player, Attributes.MAX_HEALTH, BLESSING_HP_ID, 0.2,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 6 -> { // Mana Flow: x2 Mana Regen (через переменные)
                // Обрабатывается в системе маны
            }
            case 7 -> { // Talent: x2 Experience (ты делаешь сам)
                // Обрабатывается в XP эвентах
            }
            case 8 -> { // Лунный Зенит: эффект в tick-хендлере
                // applyLunarZenith() вызывается каждый тик
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // ПРИМЕНЕНИЕ НЕЙТРАЛЬНЫХ
    // ═══════════════════════════════════════════════════════════════
    
    private static void applyNeutral(ServerPlayer player, int id) {
        switch (id) {
            case 1 -> { // Тяжёлая Рука: +30% damage, -25% Attack Speed
                addModifier(player, Attributes.ATTACK_DAMAGE, NEUTRAL_HEAVY_DAMAGE_ID, 0.3,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                addModifier(player, Attributes.ATTACK_SPEED, NEUTRAL_HEAVY_AS_ID, -0.25,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            case 2 -> { // Лёгкая Рука: +25% Attack Speed, -10% damage
                addModifier(player, Attributes.ATTACK_SPEED, NEUTRAL_LIGHT_AS_ID, 0.25,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                addModifier(player, Attributes.ATTACK_DAMAGE, NEUTRAL_LIGHT_DAMAGE_ID, -0.1,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // HUNGRY GAMBIT - вызывается каждый тик
    // ═══════════════════════════════════════════════════════════════
    
    public static void applyHungryGambit(Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) return;
        
        var vars = serverPlayer.getData(SinsModVariables.PLAYER_VARIABLES);
        
        // Проверяем Голодный Азарт (id = 6)
        boolean hasHungryGambit = vars.Curse1 == 6 || vars.Curse2 == 6 || 
                                   vars.Curse3 == 6 || vars.Curse4 == 6 || vars.Curse5 == 6;
        
        if (!hasHungryGambit) {
            removeHungryGambitModifiers(serverPlayer);
            return;
        }
        
        FoodData food = serverPlayer.getFoodData();
        int foodLevel = food.getFoodLevel();
        boolean isNight = serverPlayer.level().getDayTime() % 24000 >= 13000;
        
        // Ночью + голод < 3 иконок (6 единиц) = слепота
        if (isNight && foodLevel < 6) {
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, false, false));
        }
        
        // При голоде < 3 иконок = +25% урона/скорости/скорости атаки
        if (foodLevel < 6) {
            addModifier(serverPlayer, Attributes.ATTACK_DAMAGE, HUNGRY_GAMBIT_DAMAGE_ID, 0.25,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(serverPlayer, Attributes.MOVEMENT_SPEED, HUNGRY_GAMBIT_SPEED_ID, 0.25,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(serverPlayer, Attributes.ATTACK_SPEED, HUNGRY_GAMBIT_AS_ID, 0.25,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        } else {
            removeHungryGambitModifiers(serverPlayer);
        }
    }
    
    private static void removeHungryGambitModifiers(ServerPlayer player) {
        AttributeInstance damageAttr = player.getAttribute(Attributes.ATTACK_DAMAGE);
        AttributeInstance speedAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        AttributeInstance asAttr = player.getAttribute(Attributes.ATTACK_SPEED);
        
        if (damageAttr != null) damageAttr.removeModifier(HUNGRY_GAMBIT_DAMAGE_ID);
        if (speedAttr != null) speedAttr.removeModifier(HUNGRY_GAMBIT_SPEED_ID);
        if (asAttr != null) asAttr.removeModifier(HUNGRY_GAMBIT_AS_ID);
    }

    // ═══════════════════════════════════════════════════════════════
    // HUNGRY GAMBIT - при убийстве восстанавливает голод
    // ═══════════════════════════════════════════════════════════════
    
    public static void onKillRestoreHunger(Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) return;
        
        var vars = serverPlayer.getData(SinsModVariables.PLAYER_VARIABLES);
        
        boolean hasHungryGambit = vars.Curse1 == 6 || vars.Curse2 == 6 || 
                                   vars.Curse3 == 6 || vars.Curse4 == 6 || vars.Curse5 == 6;
        
        if (hasHungryGambit) {
            FoodData food = serverPlayer.getFoodData();
            int newFood = Math.min(20, food.getFoodLevel() + 2);
            food.setFoodLevel(newFood);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // LUNAR ZENITH - вызывается каждый тик
    // ═══════════════════════════════════════════════════════════════

    public static void applyLunarZenith(Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) return;
        
        var vars = serverPlayer.getData(SinsModVariables.PLAYER_VARIABLES);
        
        // Проверяем Лунный Зенит (blessing id = 8)
        boolean hasLunarZenith = vars.Blessing1 == 8 || vars.Blessing2 == 8 || 
                                  vars.Blessing3 == 8 || vars.Blessing4 == 8 || vars.Blessing5 == 8;
        
        if (!hasLunarZenith) {
            removeLunarZenithModifiers(serverPlayer);
            return;
        }
        
        // Полночь в Minecraft: 18000 тиков
        // Окно активации: 18000 - 19200 (1 минута = 1200 тиков)
        long dayTime = serverPlayer.level().getDayTime() % 24000;
        boolean isMidnight = dayTime >= 18000 && dayTime < 19200;
        
        if (isMidnight) {
            // +200% ко всем статам
            addModifier(serverPlayer, Attributes.MAX_HEALTH, LUNAR_ZENITH_HP_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(serverPlayer, Attributes.ATTACK_DAMAGE, LUNAR_ZENITH_DAMAGE_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(serverPlayer, Attributes.MOVEMENT_SPEED, LUNAR_ZENITH_SPEED_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(serverPlayer, Attributes.ARMOR, LUNAR_ZENITH_ARMOR_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            addModifier(serverPlayer, Attributes.ATTACK_SPEED, LUNAR_ZENITH_AS_ID, 2.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        } else {
            removeLunarZenithModifiers(serverPlayer);
        }
    }

    private static void removeLunarZenithModifiers(ServerPlayer player) {
        AttributeInstance healthAttr = player.getAttribute(Attributes.MAX_HEALTH);
        AttributeInstance damageAttr = player.getAttribute(Attributes.ATTACK_DAMAGE);
        AttributeInstance speedAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        AttributeInstance armorAttr = player.getAttribute(Attributes.ARMOR);
        AttributeInstance asAttr = player.getAttribute(Attributes.ATTACK_SPEED);
        
        if (healthAttr != null) healthAttr.removeModifier(LUNAR_ZENITH_HP_ID);
        if (damageAttr != null) damageAttr.removeModifier(LUNAR_ZENITH_DAMAGE_ID);
        if (speedAttr != null) speedAttr.removeModifier(LUNAR_ZENITH_SPEED_ID);
        if (armorAttr != null) armorAttr.removeModifier(LUNAR_ZENITH_ARMOR_ID);
        if (asAttr != null) asAttr.removeModifier(LUNAR_ZENITH_AS_ID);
    }

    // ═══════════════════════════════════════════════════════════════
    // УТИЛИТА
    // ═══════════════════════════════════════════════════════════════
    
    private static void addModifier(ServerPlayer player, 
                                     Holder<Attribute> attribute,
                                     ResourceLocation id, 
                                     double amount, 
                                     AttributeModifier.Operation operation) {
        AttributeInstance attr = player.getAttribute(attribute);
        if (attr != null) {
            attr.removeModifier(id);
            attr.addPermanentModifier(new AttributeModifier(id, amount, operation));
        }
    }
}