package com.cybercat5555.morphlame.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class MothParticle extends SimpleAnimatedParticle {
    public MothParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites, float gravity) {
        super(level, x, y, z, sprites, gravity);
    }

    @SuppressWarnings("ClassCanBeRecord")
    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(final SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(
                final SimpleParticleType options,
                final ClientLevel level,
                final double x,
                final double y,
                final double z,
                final double xAux,
                final double yAux,
                final double zAux,
                final RandomSource random
        ) {
            MothParticle mothParticle = new MothParticle(level, x, y, z, this.sprites, 0.0F);
            mothParticle.setParticleSpeed(
                    xAux + (random.nextFloat() * 2.0F - 1.0F) * 0.4F,
                    yAux + (random.nextFloat() * 2.0F - 1.0F) * 0.4F,
                    zAux + (random.nextFloat() * 2.0F - 1.0F) * 0.4F
            );
            return mothParticle;
        }
    }
}
