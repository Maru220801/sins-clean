package net.mcreator.sins.skills;

import net.minecraft.world.entity.projectile.Projectile;

/**
 * Результат столкновения двух снарядов.
 */
public record CollisionResult(
    Outcome outcome,
    Projectile proj1,
    Projectile proj2,
    float slowFactor
) {
    
    public enum Outcome {
        NONE,   // Нет столкновения
        WIN,    // proj1 победил, proj2 проиграл
        DRAW    // Ничья (оба уничтожаются)
    }
    
    /**
     * Нет столкновения
     */
    public static CollisionResult none() {
        return new CollisionResult(Outcome.NONE, null, null, 1.0f);
    }
    
    /**
     * Победа proj1 над proj2
     * @param proj1 Победитель
     * @param proj2 Проигравший
     * @param slowFactor Множитель скорости для победителя (1.0 = без замедления)
     */
    public static CollisionResult win(Projectile proj1, Projectile proj2, float slowFactor) {
        return new CollisionResult(Outcome.WIN, proj1, proj2, slowFactor);
    }
    
    /**
     * Ничья (оба уничтожаются)
     * @param proj1 Снаряд 1
     * @param proj2 Снаряд 2
     */
    public static CollisionResult draw(Projectile proj1, Projectile proj2) {
        return new CollisionResult(Outcome.DRAW, proj1, proj2, 1.0f);
    }
    
    /**
     * Получить победителя (если есть)
     */
    public Projectile winner() {
        return outcome == Outcome.WIN ? proj1 : null;
    }
    
    /**
     * Получить проигравшего (если есть)
     */
    public Projectile loser() {
        return outcome == Outcome.WIN ? proj2 : null;
    }
}
