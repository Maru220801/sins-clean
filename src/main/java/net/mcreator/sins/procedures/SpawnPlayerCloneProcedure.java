package net.mcreator.sins.procedures;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.mcreator.sins.entity.CloneManager;
import net.mcreator.sins.entity.PlayerCloneEntity;

import java.util.*;

public class SpawnPlayerCloneProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (entity == null) return;
        if (world.isClientSide()) return;
        if (!(entity instanceof ServerPlayer owner)) return;
        if (!(world instanceof ServerLevel level)) return;

        System.out.println("[Clone] === execute() called ===");

        try {
            if (!CloneManager.canSpawnClone(owner)) {
                String cdInfo = CloneManager.getCooldownInfo(owner);
                int active = CloneManager.getCloneCount(owner);
                owner.displayClientMessage(
                    net.minecraft.network.chat.Component.literal(
                        "§cМаксимум клонов: " + active + "/" + CloneManager.MAX_CLONES + cdInfo
                    ),
                    true
                );
                System.out.println("[Clone] Cannot spawn - max reached");
                return;
            }

            // Получаем профиль владельца
            GameProfile ownerProfile = owner.getGameProfile();
            System.out.println("[Clone] Owner: " + ownerProfile.getName());

            // Создаём профиль клона
            GameProfile cloneProfile = new GameProfile(
                UUID.randomUUID(),
                ownerProfile.getName()
            );

            // Копируем свойства скина (если есть)
            for (Map.Entry<String, Collection<Property>> entry : ownerProfile.getProperties().asMap().entrySet()) {
                for (Property prop : entry.getValue()) {
                    cloneProfile.getProperties().put(entry.getKey(), prop);
                }
            }

            System.out.println("[Clone] Creating clone entity...");

            // Создаём клона
            PlayerCloneEntity clone = new PlayerCloneEntity(level, cloneProfile, owner);

            System.out.println("[Clone] Clone created, UUID: " + clone.getUUID());

            // Отправляем PlayerInfo всем
            ClientboundPlayerInfoUpdatePacket infoPacket =
                ClientboundPlayerInfoUpdatePacket.createPlayerInitializing(List.of(clone));

            for (ServerPlayer viewer : level.players()) {
                viewer.connection.send(infoPacket);
            }

            System.out.println("[Clone] PlayerInfo sent, adding to world...");

            // Добавляем в мир (с задержкой в 1 тик чтобы PlayerInfo обработался)
            level.getServer().execute(() -> {
                try {
                    level.addFreshEntity(clone);
                    System.out.println("[Clone] Added to world!");

                    CloneManager.registerClone(owner, clone);

                    // Отправляем спавн и экипировку
                    for (ServerPlayer viewer : level.players()) {
                        try {
                            viewer.connection.send(new ClientboundAddEntityPacket(
                                clone.getId(),
                                clone.getUUID(),
                                clone.getX(),
                                clone.getY(),
                                clone.getZ(),
                                clone.getXRot(),
                                clone.getYRot(),
                                clone.getType(),
                                0,
                                clone.getDeltaMovement(),
                                clone.getYHeadRot()
                            ));

                            var nonDefault = clone.getEntityData().getNonDefaultValues();
                            if (nonDefault != null) {
                                viewer.connection.send(new ClientboundSetEntityDataPacket(
                                    clone.getId(), nonDefault
                                ));
                            }

                            List<Pair<EquipmentSlot, ItemStack>> equipment = new ArrayList<>();
                            for (EquipmentSlot slot : EquipmentSlot.values()) {
                                ItemStack item = clone.getItemBySlot(slot);
                                if (!item.isEmpty()) {
                                    equipment.add(Pair.of(slot, item));
                                }
                            }
                            if (!equipment.isEmpty()) {
                                viewer.connection.send(new ClientboundSetEquipmentPacket(
                                    clone.getId(), equipment
                                ));
                            }
                        } catch (Exception e) {
                            System.err.println("[Clone] Packet error: " + e.getMessage());
                        }
                    }

                    // Эффекты
                    level.sendParticles(ParticleTypes.FLASH,
                        clone.getX(), clone.getY() + 1, clone.getZ(),
                        1, 0, 0, 0, 0);
                    level.sendParticles(ParticleTypes.END_ROD,
                        clone.getX(), clone.getY() + 1, clone.getZ(),
                        15, 0.5, 1.0, 0.5, 0.1);

                    int count = CloneManager.getCloneCount(owner);
                    owner.displayClientMessage(
                        net.minecraft.network.chat.Component.literal(
                            "§aКлон создан! (" + count + "/" + CloneManager.MAX_CLONES + ")"
                        ),
                        true
                    );

                    System.out.println("[Clone] DONE! Total: " + count);

                } catch (Exception e) {
                    System.err.println("[Clone] ERROR in execute(): " + e.getMessage());
                    e.printStackTrace();
                }
            });

        } catch (Exception e) {
            System.err.println("[Clone] CRITICAL ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}