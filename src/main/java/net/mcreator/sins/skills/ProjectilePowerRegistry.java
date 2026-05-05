package net.mcreator.sins.skills;

import net.minecraft.world.entity.projectile.Projectile;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.SkillHoldManager;

/**
 * Реестр силы снарядов для системы коллизий.
 * 
 * Формат: register("ИмяКласса", base, perLevel, perMP, perSpeed, perHold);
 * 
 * По умолчанию все коэффициенты = 1.0 (гибридная система)
 * Настраивай только те снаряды, где нужен особый баланс.
 * 
 * Формула силы:
 * Power = (base + level*perLevel + magicPower*perMP + speed*perSpeed + holdTicks*perHold + visualScale*perVisual)
 *         * powerCoef + powerBonus
 */
public class ProjectilePowerRegistry {
    private static final java.util.Map<String, ProjectileStats> REGISTRY = new java.util.HashMap<>();
    
    // ===== КОЭФФИЦИЕНТЫ ПО УМОЛЧАНИЮ =====
    // База 0: приоритет формируют фактические параметры снаряда (уровень/MP/скорость/заряд)
    private static final float DEFAULT_BASE = 0.0f;
    private static final float DEFAULT_PER_LEVEL = 1.0f;
    private static final float DEFAULT_PER_MP = 1.0f;
    private static final float DEFAULT_PER_SPEED = 1.0f;
    private static final float DEFAULT_PER_HOLD = 1.0f;
    private static final float DEFAULT_PER_VISUAL = 2.0f;
    
    // ===== РЕЕСТР СНАРЯДОВ =====
    // Добавляй новые снаряды сюда, не меняя код коллизий!
    static {
        // Небольшие базовые оффсеты между типами, без огромного доминирования по типу снаряда.
        register("ApocalypseMeteorEntity", 2.5f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("SupernovaProjectileEntity", 2.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        
        // ⚡ СВЯТЫЕ СНАРЯДЫ (высокая сила)
        register("LightSpearProjectileEntity", 1.8f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("HeavenlyJudgmentProjectileEntity", 1.5f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("MassHolySpearProjectileEntity", 1.2f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("MassHolySpearsEntity", 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("StarfallProjectileEntity", 1.3f, 1.0f, 1.0f, 1.0f, 1.0f);
        
        // 🔥 ОГНЕННЫЕ СНАРЯДЫ (средняя/высокая сила)
        register("CruelSunEntity", 1.2f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("HellfireEntity", 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("GehennaOrbProjectileEntity", 1.4f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("PurpleFlameOrbProjectileEntity", 0.8f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("SruelSunDownEntity", 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("SunStrikeEntity", 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("HellfireBirdEntity", 0.7f, 1.0f, 1.0f, 1.0f, 1.0f);
        
        // 🌑 ТЁМНЫЕ СНАРЯДЫ (средняя сила)
        register("DarkSphereEntity", 1.1f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("Graydemonsk2Entity", 0.9f, 1.0f, 1.0f, 1.0f, 1.0f);
        
        // 🗡️ ОБЫЧНЫЕ СНАРЯДЫ (базовая сила)
        register("KamiChigiriProjectileEntity", 0.8f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("HarritArrowEntity", 0.6f, 1.0f, 1.0f, 1.0f, 1.0f);
        register("GalanProjAirEntity", 0.7f, 1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    // ===== ВНУТРЕННИЕ СТРУКТУРЫ =====
    private static class ProjectileStats {
        final float base;
        final float perLevel;
        final float perMP;
        final float perSpeed;
        final float perHold;
        
        ProjectileStats(float base, float perLevel, float perMP, float perSpeed, float perHold) {
            this.base = base;
            this.perLevel = perLevel;
            this.perMP = perMP;
            this.perSpeed = perSpeed;
            this.perHold = perHold;
        }
    }
    
    // ===== МЕТОДЫ РЕГИСТРАЦИИ =====
    
    /**
     * Регистрация снаряда с кастомными коэффициентами
     */
    private static void register(String className, float base, float perLevel, float perMP, float perSpeed, float perHold) {
        REGISTRY.put(className, new ProjectileStats(base, perLevel, perMP, perSpeed, perHold));
    }
    
    /**
     * Регистрация снаряда с коэффициентами по умолчанию (1.0)
     */
    public static void registerDefault(String className) {
        register(className, DEFAULT_BASE, DEFAULT_PER_LEVEL, DEFAULT_PER_MP, DEFAULT_PER_SPEED, DEFAULT_PER_HOLD);
    }
    
    // ===== МЕТОДЫ ПОЛУЧЕНИЯ СИЛЫ =====
    
    /**
     * Получить силу снаряда
     * 
     * @param projectile Снаряд
     * @param owner Владелец снаряда (игрок)
     * @param level Уровень скилла
     * @param holdTicks Тики удержания (для Mass Holy Spears и т.п.)
     * @param speed Текущая скорость снаряда
     * @return Сила снаряда
     */
    public static float getPower(Projectile projectile, net.minecraft.world.entity.Entity owner, 
                                  int level, int holdTicks, double speed) {
        String className = projectile.getClass().getSimpleName();
        ProjectileStats stats = REGISTRY.get(className);
        
        if (stats == null) {
            // Если снаряд не найден в реестре — используем дефолтные значения
            stats = new ProjectileStats(DEFAULT_BASE, DEFAULT_PER_LEVEL, DEFAULT_PER_MP, DEFAULT_PER_SPEED, DEFAULT_PER_HOLD);
        }
        
        double magicPower = 0.0;
        if (owner != null) {
            try {
                var vars = owner.getData(SinsModVariables.PLAYER_VARIABLES);
                magicPower = vars.MagicPower;
            } catch (Exception e) {
                // Игрок не имеет переменных мода
            }
        }
        
        float visualScale = readVisualScale(projectile);
        float powerCoef = readPowerCoef(projectile);
        float powerBonus = readPowerBonus(projectile);

        // Формула: (base + level + MP + speed + hold + visual) * coef + bonus
        float power = stats.base 
                    + (level * stats.perLevel) 
                    + ((float)magicPower * stats.perMP) 
                    + ((float)speed * stats.perSpeed) 
                    + (holdTicks * stats.perHold)
                    + (visualScale * DEFAULT_PER_VISUAL);

        power = power * powerCoef + powerBonus;
        
        return power;
    }
    
    /**
     * Получить силу снаряда (упрощённая версия)
     * Автоматически достаёт level, holdTicks, speed из снаряда
     */
    public static float getPower(Projectile projectile) {
        net.minecraft.world.entity.Entity owner = null;
        int level = 1;
        int holdTicks = 0;
        double speed = 1.0;
        
        // Получаем владельца
        try {
            owner = projectile.getOwner();
        } catch (Exception e) {
            // Нет владельца
        }
        
        // Получаем уровень скилла из PersistentData (поддержка нескольких ключей)
        try {
            level = projectile.getPersistentData().getInt("SkillLevel");
            if (level <= 0) level = projectile.getPersistentData().getInt("skill_level");
            if (level <= 0) level = projectile.getPersistentData().getInt("Level");
            if (level <= 0) level = 1;
        } catch (Exception e) {
            level = 1;
        }
        
        // Пытаемся достать заряд/hold из самого снаряда.
        holdTicks = readHoldTicksFromProjectile(projectile);

        // Fallback: текущий hold владельца (на случай hold-скилла в момент каста)
        try {
            if (holdTicks <= 0 && owner != null) {
                holdTicks = SkillHoldManager.getHoldingTicks(owner);
            }
        } catch (Exception e) {
            // ignore
        }
        
        // Получаем скорость
        try {
            speed = projectile.getDeltaMovement().length();
        } catch (Exception e) {
            speed = 1.0;
        }
        
        return getPower(projectile, owner, level, holdTicks, speed);
    }

    private static int readHoldTicksFromProjectile(Projectile projectile) {
        try {
            var tag = projectile.getPersistentData();
            int v = tag.getInt("HoldTicks");
            if (v > 0) return v;
            v = tag.getInt("holdTicks");
            if (v > 0) return v;
            v = tag.getInt("ChargeTicks");
            if (v > 0) return v;
            v = tag.getInt("chargeTicks");
            if (v > 0) return v;
            v = tag.getInt("SkillHoldTicks");
            if (v > 0) return v;
            v = tag.getInt("MassHolySpearsHoldTicks");
            if (v > 0) return v;
        } catch (Exception ignored) {
        }
        return 0;
    }

    private static float readVisualScale(Projectile projectile) {
        try {
            var tag = projectile.getPersistentData();
            if (tag.contains("CollisionVisualScale")) {
                return (float) Math.max(0.0, tag.getDouble("CollisionVisualScale"));
            }
            if (tag.contains("VisualScale")) {
                return (float) Math.max(0.0, tag.getDouble("VisualScale"));
            }
        } catch (Exception ignored) {
        }
        return 1.0f;
    }

    private static float readPowerCoef(Projectile projectile) {
        try {
            var tag = projectile.getPersistentData();
            if (tag.contains("CollisionPowerCoef")) {
                return (float) Math.max(0.1, tag.getDouble("CollisionPowerCoef"));
            }
        } catch (Exception ignored) {
        }
        return 1.0f;
    }

    private static float readPowerBonus(Projectile projectile) {
        try {
            var tag = projectile.getPersistentData();
            if (tag.contains("CollisionPowerBonus")) {
                return (float) tag.getDouble("CollisionPowerBonus");
            }
        } catch (Exception ignored) {
        }
        return 0.0f;
    }
    
    /**
     * Проверить, зарегистрирован ли снаряд в реестре
     */
    public static boolean isRegistered(String className) {
        return REGISTRY.containsKey(className);
    }

    public static boolean isRegistered(Projectile projectile) {
        if (projectile == null) return false;
        return isRegistered(projectile.getClass().getSimpleName());
    }
    
    /**
     * Получить количество зарегистрированных снарядов
     */
    public static int getRegisteredCount() {
        return REGISTRY.size();
    }
}
