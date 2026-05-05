package net.mcreator.sins.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class ParticleDebugMixin {

    @Inject(method = "addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V", at = @At("HEAD"))
    private void debugComposterParticle(ParticleOptions particle, double x, double y, double z,
                                         double xSpeed, double ySpeed, double zSpeed, CallbackInfo ci) {
        // Ловим только COMPOSTER партиклы
        if (particle.getType() == ParticleTypes.COMPOSTER) {
            System.out.println("===========================================");
            System.out.println("[COMPOSTER PARTICLE] Position: " + x + ", " + y + ", " + z);
            System.out.println("[COMPOSTER PARTICLE] Stack trace:");
            new Exception("Who spawned this?").printStackTrace();
            System.out.println("===========================================");
        }
    }
}