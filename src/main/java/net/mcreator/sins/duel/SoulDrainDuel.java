package net.mcreator.sins.duel;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

import java.util.Random;
import java.util.UUID;

public class SoulDrainDuel {

    public enum Phase {
        COUNTDOWN,
        ACTIVE,
        FINISHING,
        RESOLVED
    }

    public enum QTEKey {
        W, A, S, D;

        public static QTEKey random(Random rand) {
            return values()[rand.nextInt(4)];
        }

        public int getGLFWKey() {
            return switch (this) {
                case W -> 87;
                case A -> 65;
                case S -> 83;
                case D -> 68;
            };
        }
    }

    public enum Result {
        DEMON_WIN,
        VICTIM_WIN,
        TIMEOUT,
        CANCELLED
    }

    private final UUID duelId;
    private final UUID demonId;
    private final int victimEntityId;
    private final boolean victimIsPlayer;
    private final float victimMaxMana;

    private float bar = 50.0f;
    private static final float BAR_MIN = 0.0f;
    private static final float BAR_MAX = 100.0f;
    private static final float DEMON_WIN_THRESHOLD = 85.0f;
    private static final float VICTIM_WIN_THRESHOLD = 15.0f;

    private QTEKey casterKey;
    private QTEKey victimKey;
    private long casterKeySpawnTime;
    private long victimKeySpawnTime;
    private float keyTimeLimit = 1.0f;

    private float casterKeyX = 0.5f;
    private float casterKeyY = 0.5f;
    private float victimKeyX = 0.5f;
    private float victimKeyY = 0.5f;

    private int casterCombo = 0;
    private int victimCombo = 0;
    private int casterMaxCombo = 0;
    private int victimMaxCombo = 0;
    private int casterWrongPresses = 0;
    private int victimWrongPresses = 0;

    private final int skillLevel;
    private float pushAmount;
    private float manaPerSecond;
    private float npcPushRate;

    private Phase phase = Phase.COUNTDOWN;
    private float countdownTimer = 3.0f;
    private float elapsed = 0;
    private float totalDuration;
    private Result result = null;

    private final Random random = new Random();

    public SoulDrainDuel(ServerPlayer demon, LivingEntity victim, int skillLevel, float victimMaxMana) {
        this.duelId = UUID.randomUUID();
        this.demonId = demon.getUUID();
        this.victimEntityId = victim.getId();
        this.victimIsPlayer = victim instanceof net.minecraft.world.entity.player.Player;
        this.victimMaxMana = victimMaxMana;
        this.skillLevel = skillLevel;

        configureDifficulty(skillLevel);

        this.casterKey = QTEKey.random(random);
        this.victimKey = QTEKey.random(random);
        this.casterKeySpawnTime = System.currentTimeMillis();
        this.victimKeySpawnTime = System.currentTimeMillis();

        randomizeCasterKeyPosition();
        randomizeVictimKeyPosition();
    }

    private void configureDifficulty(int level) {
        this.pushAmount = 4.0f + level * 0.15f;
        this.manaPerSecond = 3.0f + level * 0.2f;
        this.totalDuration = 25.0f + level * 0.5f;
        this.keyTimeLimit = 1.1f - level * 0.015f;
        this.keyTimeLimit = Math.max(0.7f, keyTimeLimit);
        this.npcPushRate = 1.5f + level * 0.15f;
    }

    private void randomizeCasterKeyPosition() {
        casterKeyX = 0.2f + random.nextFloat() * 0.6f;
        casterKeyY = 0.25f + random.nextFloat() * 0.4f;
    }

    private void randomizeVictimKeyPosition() {
        victimKeyX = 0.2f + random.nextFloat() * 0.6f;
        victimKeyY = 0.25f + random.nextFloat() * 0.4f;
    }

    public KeyPressResult processCasterKeyPress(QTEKey pressed) {
        if (phase != Phase.ACTIVE && phase != Phase.FINISHING) {
            return KeyPressResult.IGNORED;
        }

        if (pressed == casterKey) {
            long reactionTime = System.currentTimeMillis() - casterKeySpawnTime;
            float timeBonus = calculateTimeBonus(reactionTime);
            float comboBonus = calculateComboBonus(casterCombo);

            float totalPush = pushAmount + timeBonus + comboBonus;
            bar = Math.min(BAR_MAX, bar + totalPush);

            casterCombo++;
            casterMaxCombo = Math.max(casterMaxCombo, casterCombo);
            casterWrongPresses = 0;

            generateNextCasterKey();
            return KeyPressResult.CORRECT;
        } else {
            casterCombo = 0;
            casterWrongPresses++;

            float penalty = 1.5f + casterWrongPresses * 0.3f;
            bar = Math.max(BAR_MIN, bar - penalty);

            generateNextCasterKey();
            return KeyPressResult.WRONG;
        }
    }

    public KeyPressResult processVictimKeyPress(QTEKey pressed) {
        if (phase != Phase.ACTIVE && phase != Phase.FINISHING) {
            return KeyPressResult.IGNORED;
        }

        if (pressed == victimKey) {
            long reactionTime = System.currentTimeMillis() - victimKeySpawnTime;
            float timeBonus = calculateTimeBonus(reactionTime);
            float comboBonus = calculateComboBonus(victimCombo);

            float totalPush = pushAmount + timeBonus + comboBonus;
            bar = Math.max(BAR_MIN, bar - totalPush);

            victimCombo++;
            victimMaxCombo = Math.max(victimMaxCombo, victimCombo);
            victimWrongPresses = 0;

            generateNextVictimKey();
            return KeyPressResult.CORRECT;
        } else {
            victimCombo = 0;
            victimWrongPresses++;

            float penalty = 1.5f + victimWrongPresses * 0.3f;
            bar = Math.min(BAR_MAX, bar + penalty);

            generateNextVictimKey();
            return KeyPressResult.WRONG;
        }
    }

    private void generateNextCasterKey() {
        QTEKey newKey = QTEKey.random(random);
        while (newKey == this.casterKey) {
            newKey = QTEKey.random(random);
        }
        this.casterKey = newKey;
        this.casterKeySpawnTime = System.currentTimeMillis();
        randomizeCasterKeyPosition();
    }

    private void generateNextVictimKey() {
        QTEKey newKey = QTEKey.random(random);
        while (newKey == this.victimKey) {
            newKey = QTEKey.random(random);
        }
        this.victimKey = newKey;
        this.victimKeySpawnTime = System.currentTimeMillis();
        randomizeVictimKeyPosition();
    }

    private float calculateTimeBonus(long reactionMs) {
        if (reactionMs < 100) return 3.0f;
        if (reactionMs < 200) return 2.0f;
        if (reactionMs < 350) return 1.0f;
        if (reactionMs < 500) return 0.5f;
        return 0.0f;
    }

    private float calculateComboBonus(int combo) {
        if (combo >= 20) return 3.0f;
        if (combo >= 15) return 2.5f;
        if (combo >= 10) return 2.0f;
        if (combo >= 5) return 1.0f;
        if (combo >= 3) return 0.5f;
        return 0.0f;
    }

    public void tick(float deltaTime) {
        elapsed += deltaTime;

        switch (phase) {
            case COUNTDOWN -> {
                countdownTimer -= deltaTime;
                if (countdownTimer <= 0) {
                    phase = Phase.ACTIVE;
                    casterKeySpawnTime = System.currentTimeMillis();
                    victimKeySpawnTime = System.currentTimeMillis();
                }
            }
            case ACTIVE -> {
                tickActive(deltaTime);
                if (elapsed > totalDuration * 0.8f) {
                    phase = Phase.FINISHING;
                }
            }
            case FINISHING -> {
                tickActive(deltaTime);
                if (elapsed > totalDuration) {
                    resolveByTimeout();
                }
            }
            case RESOLVED -> {
            }
        }
    }

    private void tickActive(float deltaTime) {
        if (!victimIsPlayer) {
            bar = Math.max(BAR_MIN, bar - npcPushRate * deltaTime);
        }

        long casterKeyElapsed = System.currentTimeMillis() - casterKeySpawnTime;
        if (casterKeyElapsed > keyTimeLimit * 1000) {
            casterCombo = 0;
            bar = Math.max(BAR_MIN, bar - 1.5f);
            generateNextCasterKey();
        }

        if (victimIsPlayer) {
            long victimKeyElapsed = System.currentTimeMillis() - victimKeySpawnTime;
            if (victimKeyElapsed > keyTimeLimit * 1000) {
                victimCombo = 0;
                bar = Math.min(BAR_MAX, bar + 1.5f);
                generateNextVictimKey();
            }
        }

        checkWinCondition();
    }

    private void checkWinCondition() {
        if (bar >= DEMON_WIN_THRESHOLD) {
            result = Result.DEMON_WIN;
            phase = Phase.RESOLVED;
        } else if (bar <= VICTIM_WIN_THRESHOLD) {
            result = Result.VICTIM_WIN;
            phase = Phase.RESOLVED;
        }
    }

    private void resolveByTimeout() {
        result = bar >= 50.0f ? Result.DEMON_WIN : Result.VICTIM_WIN;
        phase = Phase.RESOLVED;
    }

    public void cancel() {
        result = Result.CANCELLED;
        phase = Phase.RESOLVED;
    }

    public UUID getDuelId() { return duelId; }
    public UUID getDemonId() { return demonId; }
    public int getVictimEntityId() { return victimEntityId; }
    public boolean isVictimPlayer() { return victimIsPlayer; }
    public float getVictimMaxMana() { return victimMaxMana; }
    public float getBar() { return bar; }
    public QTEKey getCasterKey() { return casterKey; }
    public QTEKey getVictimKey() { return victimKey; }
    public long getCasterKeySpawnTime() { return casterKeySpawnTime; }
    public long getVictimKeySpawnTime() { return victimKeySpawnTime; }
    public float getCasterKeyX() { return casterKeyX; }
    public float getCasterKeyY() { return casterKeyY; }
    public float getVictimKeyX() { return victimKeyX; }
    public float getVictimKeyY() { return victimKeyY; }
    public Phase getPhase() { return phase; }
    public int getCasterCombo() { return casterCombo; }
    public int getVictimCombo() { return victimCombo; }
    public int getCasterMaxCombo() { return casterMaxCombo; }
    public int getVictimMaxCombo() { return victimMaxCombo; }
    public float getCountdownTimer() { return countdownTimer; }
    public Result getResult() { return result; }
    public float getElapsed() { return elapsed; }
    public float getTotalDuration() { return totalDuration; }
    public float getKeyTimeLimit() { return keyTimeLimit; }
    public float getManaPerSecond() { return manaPerSecond; }
    public int getSkillLevel() { return skillLevel; }
    public boolean isResolved() { return phase == Phase.RESOLVED; }
    public boolean isActive() { return phase == Phase.ACTIVE || phase == Phase.FINISHING; }

    public float getTimeRemaining() {
        return Math.max(0, totalDuration - elapsed);
    }

    public enum KeyPressResult {
        CORRECT,
        WRONG,
        IGNORED
    }
}