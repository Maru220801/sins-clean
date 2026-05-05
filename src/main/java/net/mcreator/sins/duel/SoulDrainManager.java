package net.mcreator.sins.duel;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import com.lowdragmc.photon.command.RemoveEntityEffectCommand;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.SoulDrainEndPacket;
import net.mcreator.sins.network.SoulDrainStartPacket;
import net.mcreator.sins.network.SoulDrainSyncPacket;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SoulDrainManager {

    private static final SoulDrainManager INSTANCE = new SoulDrainManager();
    public static SoulDrainManager get() { return INSTANCE; }

    private final Map<UUID, SoulDrainDuel> activeDuels = new ConcurrentHashMap<>();
    private final Set<Integer> lockedVictims = ConcurrentHashMap.newKeySet();
    private final Set<UUID> lockedCasters = ConcurrentHashMap.newKeySet();

    private int syncCounter = 0;

    private SoulDrainManager() {}

    public boolean tryStartDuel(ServerPlayer demon, LivingEntity victim, int skillLevel) {
        UUID demonId = demon.getUUID();

        if (activeDuels.containsKey(demonId) || lockedCasters.contains(demonId)) return false;
        if (lockedVictims.contains(demon.getId())) return false;
        if (lockedVictims.contains(victim.getId())) return false;

        if (victim instanceof ServerPlayer victimPlayer && lockedCasters.contains(victimPlayer.getUUID())) {
            return false;
        }

        if (victim.isDeadOrDying() || demon.isDeadOrDying()) return false;
        if (demon.distanceTo(victim) > 10) return false;

        float victimMaxMana = 100.0f;
        if (victim instanceof ServerPlayer victimPlayer) {
            var victimVars = victimPlayer.getData(SinsModVariables.PLAYER_VARIABLES);
            victimMaxMana = (float) victimVars.max_mana;
        }

        SoulDrainDuel duel = new SoulDrainDuel(demon, victim, skillLevel, victimMaxMana);
        activeDuels.put(demonId, duel);
        lockedVictims.add(victim.getId());
        lockedCasters.add(demonId);

        PacketDistributor.sendToPlayer(demon, new SoulDrainStartPacket(
            duel.getDuelId(),
            victim.getId(),
            victim.getDisplayName().getString(),
            true,
            duel.getCasterKey().ordinal(),
            duel.getCasterKeyX(),
            duel.getCasterKeyY(),
            duel.getKeyTimeLimit(),
            duel.getTotalDuration(),
            skillLevel
        ));

        if (victim instanceof ServerPlayer victimPlayer) {
            PacketDistributor.sendToPlayer(victimPlayer, new SoulDrainStartPacket(
                duel.getDuelId(),
                demon.getId(),
                demon.getDisplayName().getString(),
                false,
                duel.getVictimKey().ordinal(),
                duel.getVictimKeyX(),
                duel.getVictimKeyY(),
                duel.getKeyTimeLimit(),
                duel.getTotalDuration(),
                skillLevel
            ));
        }

        spawnDuelEffects(demon, victim);
        return true;
    }

    public void tick(ServerLevel level) {
        float deltaTime = 1.0f / 20.0f;
        syncCounter++;

        Iterator<Map.Entry<UUID, SoulDrainDuel>> it = activeDuels.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, SoulDrainDuel> entry = it.next();
            UUID demonId = entry.getKey();
            SoulDrainDuel duel = entry.getValue();

            ServerPlayer demon = level.getServer().getPlayerList().getPlayer(demonId);
            if (demon == null || demon.isDeadOrDying()) {
                sendEndPacketToAll(duel, level, SoulDrainDuel.Result.CANCELLED);
                unregisterDuel(duel);
                cleanupVisualsAndCooldown(duel, level, SoulDrainDuel.Result.CANCELLED);
                it.remove();
                continue;
            }

            LivingEntity victim = (LivingEntity) level.getEntity(duel.getVictimEntityId());
            if (victim == null || victim.isDeadOrDying()) {
                sendEndPacketToAll(duel, level, SoulDrainDuel.Result.DEMON_WIN);
                unregisterDuel(duel);
                cleanupVisualsAndCooldown(duel, level, SoulDrainDuel.Result.DEMON_WIN);
                it.remove();
                continue;
            }

            if (demon.distanceTo(victim) > 15) {
                sendEndPacketToAll(duel, level, SoulDrainDuel.Result.CANCELLED);
                unregisterDuel(duel);
                cleanupVisualsAndCooldown(duel, level, SoulDrainDuel.Result.CANCELLED);
                it.remove();
                continue;
            }

            if (duel.isActive()) {
                var vars = demon.getData(SinsModVariables.PLAYER_VARIABLES);
                float manaCost = duel.getManaPerSecond() * deltaTime;
                if (vars.Minmana < manaCost) {
                    sendEndPacketToAll(duel, level, SoulDrainDuel.Result.VICTIM_WIN);
                    unregisterDuel(duel);
                    applyFinalEffects(duel, demon, victim, SoulDrainDuel.Result.VICTIM_WIN);
                    cleanupVisualsAndCooldown(duel, level, SoulDrainDuel.Result.VICTIM_WIN);
                    it.remove();
                    continue;
                }
                vars.Minmana -= manaCost;
                vars.markSyncDirty();
            }

            freezeEntities(demon, victim);
            lookAt(demon, victim);

            duel.tick(deltaTime);

            if (syncCounter % 2 == 0) {
                syncDuel(duel, demon, victim);
            }

            if (duel.isResolved()) {
                SoulDrainDuel.Result result = duel.getResult();

                // СНАЧАЛА убираем из дуэли
                unregisterDuel(duel);

                // ПОТОМ применяем эффекты
                applyFinalEffects(duel, demon, victim, result);

                // ПОТОМ шлём пакет конца
                SoulDrainEndPacket endPacket = new SoulDrainEndPacket(duel.getDuelId(), result.ordinal());
                PacketDistributor.sendToPlayer(demon, endPacket);
                if (victim instanceof ServerPlayer victimPlayer) {
                    PacketDistributor.sendToPlayer(victimPlayer, endPacket);
                }

                // И в конце чистим визуал / кд
                cleanupVisualsAndCooldown(duel, level, result);
                it.remove();
            }
        }
    }

    private void unregisterDuel(SoulDrainDuel duel) {
        activeDuels.remove(duel.getDemonId());
        lockedVictims.remove(duel.getVictimEntityId());
        lockedCasters.remove(duel.getDemonId());
    }

    private void applyFinalEffects(SoulDrainDuel duel, ServerPlayer demon, LivingEntity victim, SoulDrainDuel.Result result) {
        switch (result) {
            case DEMON_WIN -> {
                float drainPercent = 0.25f + duel.getSkillLevel() * 0.02f;
                float damage = victim.getMaxHealth() * drainPercent;

                victim.hurt(demon.damageSources().magic(), damage);
                demon.heal(damage);

                var vars = demon.getData(SinsModVariables.PLAYER_VARIABLES);
                float manaRestore = duel.getVictimMaxMana() * (0.2f + duel.getSkillLevel() * 0.03f);
                vars.Minmana = vars.Minmana + manaRestore;
                vars.markSyncDirty();

                victim.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 1));
                victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));

                spawnDemonWinEffect(demon, victim);
            }
            case VICTIM_WIN -> {
                demon.hurt(demon.damageSources().magic(), 8.0f);

                Vec3 knockback = demon.position().subtract(victim.position()).normalize().scale(1.5);
                demon.push(knockback.x, 0.4, knockback.z);
                demon.hurtMarked = true;

                demon.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));

                spawnVictimWinEffect(demon, victim);
            }
            case TIMEOUT, CANCELLED -> {
                demon.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 40, 0));
            }
        }
    }

    private void sendEndPacketToAll(SoulDrainDuel duel, ServerLevel level, SoulDrainDuel.Result result) {
        ServerPlayer demon = level.getServer().getPlayerList().getPlayer(duel.getDemonId());
        LivingEntity victim = (LivingEntity) level.getEntity(duel.getVictimEntityId());

        SoulDrainEndPacket endPacket = new SoulDrainEndPacket(duel.getDuelId(), result.ordinal());

        if (demon != null) PacketDistributor.sendToPlayer(demon, endPacket);
        if (victim instanceof ServerPlayer victimPlayer) PacketDistributor.sendToPlayer(victimPlayer, endPacket);
    }

    public void handleCasterKeyPress(ServerPlayer caster, SoulDrainDuel.QTEKey key) {
        SoulDrainDuel duel = activeDuels.get(caster.getUUID());
        if (duel == null) return;

        duel.processCasterKeyPress(key);

        LivingEntity victim = (LivingEntity) caster.level().getEntity(duel.getVictimEntityId());
        if (victim != null) syncDuel(duel, caster, victim);
    }

    public void handleVictimKeyPress(ServerPlayer victim, SoulDrainDuel.QTEKey key) {
        for (SoulDrainDuel duel : activeDuels.values()) {
            if (duel.getVictimEntityId() == victim.getId()) {
                duel.processVictimKeyPress(key);

                ServerPlayer demon = victim.getServer().getPlayerList().getPlayer(duel.getDemonId());
                if (demon != null) syncDuel(duel, demon, victim);
                return;
            }
        }
    }

    private void syncDuel(SoulDrainDuel duel, ServerPlayer demon, LivingEntity victim) {
        SoulDrainSyncPacket casterPacket = new SoulDrainSyncPacket(
            duel.getDuelId(),
            duel.getBar(),
            duel.getCasterKey().ordinal(),
            duel.getCasterKeyX(),
            duel.getCasterKeyY(),
            duel.getPhase().ordinal(),
            duel.getCasterCombo(),
            duel.getCountdownTimer(),
            duel.getKeyTimeLimit(),
            duel.getCasterKeySpawnTime(),
            duel.getTimeRemaining(),
            true
        );
        PacketDistributor.sendToPlayer(demon, casterPacket);

        if (victim instanceof ServerPlayer victimPlayer) {
            SoulDrainSyncPacket victimPacket = new SoulDrainSyncPacket(
                duel.getDuelId(),
                duel.getBar(),
                duel.getVictimKey().ordinal(),
                duel.getVictimKeyX(),
                duel.getVictimKeyY(),
                duel.getPhase().ordinal(),
                duel.getVictimCombo(),
                duel.getCountdownTimer(),
                duel.getKeyTimeLimit(),
                duel.getVictimKeySpawnTime(),
                duel.getTimeRemaining(),
                false
            );
            PacketDistributor.sendToPlayer(victimPlayer, victimPacket);
        }
    }

    private void cleanupVisualsAndCooldown(SoulDrainDuel duel, ServerLevel level, SoulDrainDuel.Result result) {
        ServerPlayer demon = level.getServer().getPlayerList().getPlayer(duel.getDemonId());
        LivingEntity victim = (LivingEntity) level.getEntity(duel.getVictimEntityId());

        if (demon != null) {
            removeEffects(demon);

            Skill skill = SkillRegistry.getByStringId("soul_drain");
            if (skill != null) {
                skill.setCooldown(demon, result == SoulDrainDuel.Result.DEMON_WIN ? 400 : 200);
            }
        }
        if (victim != null) {
            removeEffects(victim);
        }
    }

    private void spawnDuelEffects(ServerPlayer demon, LivingEntity victim) {
        EntityEffectCommand beamCmd = new EntityEffectCommand();
        beamCmd.setLocation(ResourceLocation.parse("sins:soul_drain_beam"));
        beamCmd.setEntities(List.of(demon));
        beamCmd.setOffset(new Vec3(0, 1.0, 0));
        beamCmd.setRotation(new Vec3(0, 0, 0));
        beamCmd.setScale(new Vec3(1, 1, 1));
        beamCmd.setDelay(0);
        beamCmd.setForcedDeath(false);
        beamCmd.setAllowMulti(false);
        beamCmd.setAutoRotate(EntityEffectExecutor.AutoRotate.LOOK);
        PacketDistributor.sendToAllPlayers(beamCmd);

        EntityEffectCommand victimAura = new EntityEffectCommand();
        victimAura.setLocation(ResourceLocation.parse("sins:soul_drain_victim"));
        victimAura.setEntities(List.of(victim));
        victimAura.setOffset(new Vec3(0, 0.5, 0));
        victimAura.setRotation(new Vec3(0, 0, 0));
        victimAura.setScale(new Vec3(1, 1, 1));
        victimAura.setDelay(0);
        victimAura.setForcedDeath(false);
        victimAura.setAllowMulti(false);
        victimAura.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(victimAura);

        EntityEffectCommand demonAura = new EntityEffectCommand();
        demonAura.setLocation(ResourceLocation.parse("sins:soul_drain_caster"));
        demonAura.setEntities(List.of(demon));
        demonAura.setOffset(new Vec3(0, 0.5, 0));
        demonAura.setRotation(new Vec3(0, 0, 0));
        demonAura.setScale(new Vec3(1, 1, 1));
        demonAura.setDelay(0);
        demonAura.setForcedDeath(false);
        demonAura.setAllowMulti(false);
        demonAura.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(demonAura);
    }

    private void spawnDemonWinEffect(ServerPlayer demon, LivingEntity victim) {
        EntityEffectCommand successCmd = new EntityEffectCommand();
        successCmd.setLocation(ResourceLocation.parse("sins:soul_drain_success"));
        successCmd.setEntities(List.of(victim));
        successCmd.setOffset(new Vec3(0, 1.0, 0));
        successCmd.setRotation(new Vec3(0, 0, 0));
        successCmd.setScale(new Vec3(1.5, 1.5, 1.5));
        successCmd.setDelay(0);
        successCmd.setForcedDeath(false);
        successCmd.setAllowMulti(true);
        successCmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(successCmd);
    }

    private void spawnVictimWinEffect(ServerPlayer demon, LivingEntity victim) {
        EntityEffectCommand breakCmd = new EntityEffectCommand();
        breakCmd.setLocation(ResourceLocation.parse("sins:soul_drain_break"));
        breakCmd.setEntities(List.of(victim));
        breakCmd.setOffset(new Vec3(0, 1.0, 0));
        breakCmd.setRotation(new Vec3(0, 0, 0));
        breakCmd.setScale(new Vec3(2.0, 2.0, 2.0));
        breakCmd.setDelay(0);
        breakCmd.setForcedDeath(false);
        breakCmd.setAllowMulti(true);
        breakCmd.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
        PacketDistributor.sendToAllPlayers(breakCmd);
    }

    private void removeEffects(LivingEntity entity) {
        RemoveEntityEffectCommand cmd = new RemoveEntityEffectCommand();
        cmd.setEntities(List.of(entity));
        cmd.setForce(true);
        cmd.setLocation(null);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    private void freezeEntities(ServerPlayer demon, LivingEntity victim) {
        demon.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 5, 255, false, false));
        victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 5, 255, false, false));
        demon.addEffect(new MobEffectInstance(MobEffects.JUMP, 5, 128, false, false));
        victim.addEffect(new MobEffectInstance(MobEffects.JUMP, 5, 128, false, false));
    }

    private void lookAt(ServerPlayer demon, LivingEntity victim) {
        Vec3 diff = victim.getEyePosition().subtract(demon.getEyePosition());
        double dist = diff.horizontalDistance();
        float yRot = (float) (Math.atan2(diff.z, diff.x) * (180.0 / Math.PI)) - 90.0f;
        float xRot = (float) -(Math.atan2(diff.y, dist) * (180.0 / Math.PI));
        demon.setYRot(yRot);
        demon.setXRot(xRot);
        demon.setYHeadRot(yRot);
    }

    public boolean isInDuel(UUID playerId) {
        return lockedCasters.contains(playerId);
    }

    public boolean isVictimInDuel(int entityId) {
        return lockedVictims.contains(entityId);
    }

    public boolean isEntityInAnyDuel(LivingEntity entity) {
        if (lockedVictims.contains(entity.getId())) return true;
        if (entity instanceof ServerPlayer player) {
            return lockedCasters.contains(player.getUUID());
        }
        return false;
    }

    public SoulDrainDuel getDuelForDemon(UUID demonId) {
        return activeDuels.get(demonId);
    }

    public SoulDrainDuel getDuelForVictim(int victimEntityId) {
        for (SoulDrainDuel duel : activeDuels.values()) {
            if (duel.getVictimEntityId() == victimEntityId) return duel;
        }
        return null;
    }
}