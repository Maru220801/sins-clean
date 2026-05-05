package net.mcreator.sins;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import com.lowdragmc.photon.command.RemoveEntityEffectCommand;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public final class PhotonAbyssFX {
    private PhotonAbyssFX() {}

    public static final String WIND = "demontentacleswind";
    public static final String GRAB = "demontentaclesgrab";
    public static final String IMPALE = "demontentaclesimpale";
    public static final String SHIELD = "demontentaclesshield";
    public static final String SLAM = "demontentaclesslam";
    public static final String WALK = "demontentacleswalk";
    public static final String BASIC = "demontentaclesbasic";

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath("photon", path);
    }

    public static void playOnEntity(Entity entity, String fxName) {
        playOnEntity(
            entity,
            fxName,
            new Vec3(0, -1, 0),
            new Vec3(0, 0, 0),
            new Vec3(1, 1, 1),
            EntityEffectExecutor.AutoRotate.NONE,
            true,
            true
        );
    }

    public static void playOnEntity(Entity entity, String fxName,
                                    Vec3 offset, Vec3 rotation, Vec3 scale,
                                    EntityEffectExecutor.AutoRotate autoRotate,
                                    boolean allowMulti,
                                    boolean forcedDeath) {
        EntityEffectCommand command = new EntityEffectCommand();
        command.setLocation(rl(fxName));
        command.setEntities(List.of(entity));
        command.setOffset(offset);
        command.setRotation(rotation);
        command.setScale(scale);
        command.setDelay(0);
        command.setForcedDeath(forcedDeath);
        command.setAllowMulti(allowMulti);
        command.setAutoRotate(autoRotate);
        PacketDistributor.sendToAllPlayers(command);
    }

    public static void stopOnEntity(Entity entity, String fxName, boolean force) {
        RemoveEntityEffectCommand command = new RemoveEntityEffectCommand();
        command.setEntities(List.of(entity));
        command.setForce(force);
        command.setLocation(rl(fxName));
        PacketDistributor.sendToAllPlayers(command);
    }

    public static void stopAllOnEntity(Entity entity, boolean force) {
        RemoveEntityEffectCommand command = new RemoveEntityEffectCommand();
        command.setEntities(List.of(entity));
        command.setForce(force);
        command.setLocation(null);
        PacketDistributor.sendToAllPlayers(command);
    }
}