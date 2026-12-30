package com.cybercat5555.morphlame.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LightLayer;
import org.joml.Vector3d;

public class MothParticle extends SimpleAnimatedParticle {
    public static final LightCoordsUtil.BrightnessGetter LARGER = (level, pos) -> {
        int light = Math.max(2, Math.max(level.getBrightness(LightLayer.SKY, pos), level.getBrightness(LightLayer.BLOCK, pos)));
        return LightCoordsUtil.pack(light, light);
    };

    public MothParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites, float gravity) {
        super(level, x, y, z, sprites, gravity);
    }

    @Override
    public int getLightCoords(float a) {
        BlockPos pos = BlockPos.containing(this.x, this.y, this.z);
        //noinspection deprecation
        return this.level.hasChunkAt(pos) ? LightCoordsUtil.getLightCoords(LARGER, this.level, this.level.getBlockState(pos), pos) : super.getLightCoords(a);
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
            Vector3d vec3d = new Vector3d(
                    xAux + (random.nextFloat() * 2.0F - 1.0F) * 0.4F,
                    yAux + (random.nextFloat() * 2.0F - 1.0F) * 0.4F,
                    zAux + (random.nextFloat() * 2.0F - 1.0F) * 0.4F
            );
            double speed = (random.nextFloat() + random.nextFloat() + 1.0F) * 0.15F;
            double dd = vec3d.length();
            vec3d.mul(speed * 0.4F / dd).add(0, 0.1F, 0).mul(0.2F);
            mothParticle.setParticleSpeed(vec3d.x, vec3d.y, vec3d.z);
            mothParticle.scale(0.7F);
            mothParticle.speedUpWhenYMotionIsBlocked = true;
            mothParticle.friction = 0.93F;
            mothParticle.lifetime = (int)(6.0F / (random.nextFloat() * 0.9F + 0.1F));
            return mothParticle;
        }
    }
}
