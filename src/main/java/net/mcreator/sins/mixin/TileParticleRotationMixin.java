package net.mcreator.sins.mixin;

import com.lowdragmc.photon.client.gameobject.emitter.particle.ParticleConfig;
import com.lowdragmc.photon.client.gameobject.emitter.particle.ParticleRendererSetting;
import com.lowdragmc.photon.client.gameobject.particle.TileParticle;
import net.minecraft.client.Camera;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// CPU render path fix - photon just ignores spaceRotation for Vertical/Horizontal particles,
// so if you rotate an emitter (like on a projectile with Local space) the particles stay
// stuck at world orientation. we intercept the quaternion from renderMode and multiply
// spaceRotation into it
@Mixin(value = TileParticle.class, remap = false)
public abstract class TileParticleRotationMixin {

    @Shadow
    protected abstract ParticleConfig getConfig();

    @Shadow
    public abstract Quaternionf getSpaceRotation();

    // grab the quaternion that renderMode.quaternion.apply() returns in renderInternal()
    // and slap spaceRotation on top of it
    @Redirect(
            method = "renderInternal",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/commons/lang3/function/TriFunction;apply(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            ),
            require = 0
    )
    private Object mythpiece$applyEmitterRotation(
            org.apache.commons.lang3.function.TriFunction<TileParticle, Camera, Float, Quaternionf> fn,
            Object particleObj, Object cameraObj, Object ptObj) {

        TileParticle self = (TileParticle) (Object) this;
        Quaternionf original = fn.apply(self, (Camera) cameraObj, (Float) ptObj);

        ParticleConfig cfg = getConfig();
        ParticleRendererSetting.Mode mode = cfg.renderer.getRenderMode();

        // billboard stuff already faces camera, model handles it elsewhere — skip
        if (mode == ParticleRendererSetting.Mode.Billboard
                || mode == ParticleRendererSetting.Mode.VerticalBillboard
                || mode == ParticleRendererSetting.Mode.Model) {
            return original;
        }

        // only makes sense for Local simulation space
        if (cfg.getSimulationSpace() != ParticleConfig.Space.Local) {
            return original;
        }

        Quaternionf space = getSpaceRotation();
        if (mythpiece$isIdentity(space)) {
            return original;
        }

        // order matters: space * original = base orientation first, then emitter rotation
        return new Quaternionf(space).mul(original);
    }

    @Unique
    private static boolean mythpiece$isIdentity(Quaternionf q) {
        return Math.abs(q.x) < 1e-4f
                && Math.abs(q.y) < 1e-4f
                && Math.abs(q.z) < 1e-4f
                && Math.abs(q.w - 1f) < 1e-4f;
    }
}