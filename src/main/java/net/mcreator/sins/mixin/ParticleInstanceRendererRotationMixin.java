package net.mcreator.sins.mixin;

import com.lowdragmc.photon.client.gameobject.emitter.particle.ParticleConfig;
import com.lowdragmc.photon.client.gameobject.emitter.particle.ParticleInstanceRenderer;
import com.lowdragmc.photon.client.gameobject.emitter.particle.ParticleRendererSetting;
import com.lowdragmc.photon.client.gameobject.particle.TileParticle;
import net.minecraft.client.Camera;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// same thing as TileParticleRotationMixin but for the GPU instancing path in upload().
// ordinal=0 because there are multiple TriFunction.apply() calls in there and we only
// want the first one (that's the orientation quat, the rest is unrelated)
@Mixin(value = ParticleInstanceRenderer.class, remap = false)
public class ParticleInstanceRendererRotationMixin {

    @Redirect(
            method = "upload",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/commons/lang3/function/TriFunction;apply(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;",
                    ordinal = 0
            ),
            require = 0
    )
    private Object mythpiece$applyEmitterRotationGPU(
            org.apache.commons.lang3.function.TriFunction<TileParticle, Camera, Float, Quaternionf> fn,
            Object particleObj, Object cameraObj, Object ptObj) {

        TileParticle p = (TileParticle) particleObj;
        Quaternionf original = fn.apply(p, (Camera) cameraObj, (Float) ptObj);

        ParticleConfig cfg = p.getConfig();
        ParticleRendererSetting.Mode mode = cfg.renderer.getRenderMode();

        if (mode == ParticleRendererSetting.Mode.Billboard
                || mode == ParticleRendererSetting.Mode.VerticalBillboard
                || mode == ParticleRendererSetting.Mode.Model) {
            return original;
        }

        if (cfg.getSimulationSpace() != ParticleConfig.Space.Local) {
            return original;
        }

        Quaternionf space = p.getSpaceRotation();
        if (mythpiece$isIdentity(space)) {
            return original;
        }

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