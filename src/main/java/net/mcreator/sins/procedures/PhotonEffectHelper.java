package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.BlockEffectCommand;
import com.lowdragmc.photon.command.EntityEffectCommand;
import com.lowdragmc.photon.command.RemoveBlockEffectCommand;
import com.lowdragmc.photon.command.RemoveEntityEffectCommand;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.lang.reflect.Field;
import java.util.List;

public class PhotonEffectHelper {

    // ==================== SEND EFFECTS ====================

    public static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale, boolean allowMulti) {
        sendEntityEffect(fx, target, offset, scale, allowMulti, EntityEffectExecutor.AutoRotate.NONE);
    }

    public static void sendEntityEffect(ResourceLocation fx, Entity target, Vec3 offset, Vec3 scale, boolean allowMulti, EntityEffectExecutor.AutoRotate autoRotate) {
        EntityEffectCommand cmd = new EntityEffectCommand();
        cmd.setLocation(fx);
        cmd.setEntities(List.of(target));
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(allowMulti);
        cmd.setAutoRotate(autoRotate);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    public static void sendBlockEffect(Level level, ResourceLocation fx, BlockPos pos, Vec3 offset, Vec3 scale) {
        if (!(level instanceof ServerLevel serverLevel))
            return;

        BlockEffectCommand cmd = new BlockEffectCommand();
        cmd.setLocation(fx);
        cmd.setPos(pos);
        cmd.setOffset(offset);
        cmd.setRotation(Vec3.ZERO);
        cmd.setScale(scale);
        cmd.setDelay(0);
        cmd.setForcedDeath(false);
        cmd.setAllowMulti(true);
        cmd.setCheckState(false);
        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), cmd);
    }

    // ==================== REMOVE EFFECTS ====================

    public static void removeEntityEffect(ResourceLocation fx, Entity target, boolean force) {
        RemoveEntityEffectCommand cmd = new RemoveEntityEffectCommand();
        cmd.setEntities(List.of(target));
        cmd.setLocation(fx);
        cmd.setForce(force);
        PacketDistributor.sendToAllPlayers(cmd);
    }

    public static void removeBlockEffect(Level level, ResourceLocation fx, BlockPos pos, boolean force) {
        if (!(level instanceof ServerLevel serverLevel))
            return;

        RemoveBlockEffectCommand cmd = new RemoveBlockEffectCommand();
        
        // pos не имеет сеттера, используем рефлексию
        try {
            Field posField = RemoveBlockEffectCommand.class.getDeclaredField("pos");
            posField.setAccessible(true);
            posField.set(cmd, pos);
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        
        cmd.setLocation(fx);
        cmd.setForce(force);
        PacketDistributor.sendToPlayersTrackingChunk(serverLevel, new ChunkPos(pos), cmd);
    }
}