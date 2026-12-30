package com.cybercat5555.morphlame.mixin.client;

import com.cybercat5555.morphlame.client.render.MothParticle;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SimpleAnimatedParticle.class)
public class SimpleAnimatedParticleMixin {
    @Shadow
    private boolean hasFade;

    @WrapWithCondition(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/SimpleAnimatedParticle;setAlpha(F)V"))
    private boolean mothNoAlpha(SimpleAnimatedParticle instance, float v) {
        return !(instance instanceof MothParticle) || this.hasFade;
    }
}
