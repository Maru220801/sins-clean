package net.mcreator.sins.entity;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.*;

public class CloneManager {

    public static final int MAX_CLONES = 5;
    public static final int DEATH_COOLDOWN_TICKS = 20 * 30; // 30 секунд
    public static final float LOW_HP_THRESHOLD = 0.2f; // 20%

    // UUID владельца -> список его клонов
    private static final Map<UUID, List<PlayerCloneEntity>> playerClones = new HashMap<>();
    
    // UUID владельца -> кулдауны слотов клонов [slot0_cd, slot1_cd, ...]
    private static final Map<UUID, int[]> cloneCooldowns = new HashMap<>();

    /**
     * Получить все активные клоны игрока
     */
    public static List<PlayerCloneEntity> getClones(ServerPlayer player) {
        cleanupDeadClones(player);
        return playerClones.getOrDefault(player.getUUID(), new ArrayList<>());
    }

    /**
     * Получить количество активных клонов
     */
    public static int getCloneCount(ServerPlayer player) {
        return getClones(player).size();
    }

    /**
     * Получить количество доступных слотов (без кулдауна)
     */
    public static int getAvailableSlots(ServerPlayer player) {
        int[] cooldowns = cloneCooldowns.computeIfAbsent(player.getUUID(), k -> new int[MAX_CLONES]);
        int available = 0;
        for (int i = 0; i < MAX_CLONES; i++) {
            if (cooldowns[i] <= 0) available++;
        }
        return available;
    }

    /**
     * Можно ли создать клона? (есть свободный слот без кулдауна)
     */
    public static boolean canSpawnClone(ServerPlayer player) {
        int activeClones = getCloneCount(player);
        int availableSlots = getAvailableSlots(player);
        return activeClones < availableSlots;
    }

    /**
     * Получить индекс первого свободного слота
     */
    public static int getFirstFreeSlot(ServerPlayer player) {
        int[] cooldowns = cloneCooldowns.computeIfAbsent(player.getUUID(), k -> new int[MAX_CLONES]);
        int activeClones = getCloneCount(player);
        
        int freeSlotIndex = 0;
        for (int i = 0; i < MAX_CLONES; i++) {
            if (cooldowns[i] <= 0) {
                if (freeSlotIndex >= activeClones) {
                    return i;
                }
                freeSlotIndex++;
            }
        }
        return -1;
    }

    /**
     * Зарегистрировать нового клона
     */
    public static void registerClone(ServerPlayer owner, PlayerCloneEntity clone) {
        UUID ownerId = owner.getUUID();
        
        int slot = getFirstFreeSlot(owner);
        if (slot == -1) return;
        
        clone.setSlotIndex(slot);
        playerClones.computeIfAbsent(ownerId, k -> new ArrayList<>()).add(clone);
        
        updateAllClonesStats(owner);
    }

    /**
     * Клон умер (получил урон или отозван с низким HP)
     */
    public static void onCloneDeath(PlayerCloneEntity clone) {
        UUID ownerId = clone.getOwnerUUID();
        if (ownerId == null) return;

        List<PlayerCloneEntity> clones = playerClones.get(ownerId);
        if (clones != null) {
            clones.remove(clone);
        }

        // Ставим кулдаун на слот
        int[] cooldowns = cloneCooldowns.computeIfAbsent(ownerId, k -> new int[MAX_CLONES]);
        int slot = clone.getSlotIndex();
        if (slot >= 0 && slot < MAX_CLONES) {
            cooldowns[slot] = DEATH_COOLDOWN_TICKS;
        }

        // Обновляем статы оставшихся
        if (clones != null && !clones.isEmpty()) {
            // Найти владельца и обновить
            PlayerCloneEntity any = clones.get(0);
            if (any.getOwner() instanceof ServerPlayer owner) {
                updateAllClonesStats(owner);
            }
        }
    }

    /**
     * Отозвать одного клона
     * Если HP < 20% - считается смертью (кулдаун)
     */
    public static void dismissOneClone(ServerPlayer player) {
        cleanupDeadClones(player);
        List<PlayerCloneEntity> clones = getClones(player);
        
        if (clones.isEmpty()) return;

        // Берём последнего клона
        PlayerCloneEntity clone = clones.get(clones.size() - 1);
        
        float hpPercent = clone.getHealth() / clone.getMaxHealth();
        
        if (hpPercent < LOW_HP_THRESHOLD) {
            // Низкое HP - считается смертью
            onCloneDeath(clone);
        } else {
            // Нормальное HP - просто убираем без кулдауна
            clones.remove(clone);
            updateAllClonesStats(player);
        }
        
        clone.despawnWithEffects();
    }

    /**
     * Отозвать всех клонов (без кулдауна)
     */
    public static void dismissAllClones(ServerPlayer player) {
        List<PlayerCloneEntity> clones = playerClones.remove(player.getUUID());
        if (clones != null) {
            for (PlayerCloneEntity clone : new ArrayList<>(clones)) {
                clone.despawnWithEffects();
            }
        }
    }

    /**
     * Обновить статы всех клонов (HP и урон делятся)
     */
    public static void updateAllClonesStats(ServerPlayer owner) {
        cleanupDeadClones(owner);
        List<PlayerCloneEntity> clones = getClones(owner);
        int count = clones.size();
        
        if (count == 0) return;
        
        for (PlayerCloneEntity clone : clones) {
            clone.updateStatsFromCloneCount(count);
        }
    }

    /**
     * Тикать кулдауны (вызывать каждый тик для каждого игрока)
     */
    public static void tickCooldowns(ServerPlayer player) {
        int[] cooldowns = cloneCooldowns.get(player.getUUID());
        if (cooldowns == null) return;
        
        for (int i = 0; i < MAX_CLONES; i++) {
            if (cooldowns[i] > 0) {
                cooldowns[i]--;
            }
        }
    }

    /**
     * Получить информацию о кулдаунах для отображения
     */
    public static String getCooldownInfo(ServerPlayer player) {
        int[] cooldowns = cloneCooldowns.computeIfAbsent(player.getUUID(), k -> new int[MAX_CLONES]);
        int onCooldown = 0;
        int maxCd = 0;
        
        for (int i = 0; i < MAX_CLONES; i++) {
            if (cooldowns[i] > 0) {
                onCooldown++;
                maxCd = Math.max(maxCd, cooldowns[i]);
            }
        }
        
        if (onCooldown > 0) {
            return " §7(CD: " + (maxCd / 20) + "s)";
        }
        return "";
    }

    private static void cleanupDeadClones(ServerPlayer player) {
        List<PlayerCloneEntity> clones = playerClones.get(player.getUUID());
        if (clones != null) {
            clones.removeIf(c -> c == null || c.isRemoved() || !c.isAlive());
        }
    }

    public static void onPlayerLogout(ServerPlayer player) {
        dismissAllClones(player);
        cloneCooldowns.remove(player.getUUID());
    }
}