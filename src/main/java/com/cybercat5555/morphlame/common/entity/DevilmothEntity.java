package com.cybercat5555.morphlame.common.entity;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class DevilmothEntity extends Monster {
    public DevilmothEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl<>(this, 40, false);
    }

    @Override
    public void tick() {
        super.tick();
        Level world = this.level();
        if (world.isClientSide()) {
            int color = this.hurtTime > 0 || this.deathTime > 0 ? 0xFF780C08 : 0xFF363232;
            Vec3 origin = this.getEyePosition();
            double widthFactor = this.getBbWidth() / 2;
            double heightFactor = this.getBbHeight() / 2;
            for (int i = 0; i < random.nextIntBetweenInclusive(4, 10); i++) {
                world.addParticle(
                        new DustParticleOptions(color, random.nextFloat() * 2 + 0.1F),
                        origin.x + random.nextGaussian() * widthFactor,
                        origin.y + random.nextGaussian() * heightFactor,
                        origin.z + random.nextGaussian() * widthFactor,
                        random.nextGaussian(),
                        random.nextGaussian(),
                        random.nextGaussian()
                );
            }
        }
    }

    @Override
    public void travel(final Vec3 input) {
        this.travelFlying(input, this.getSpeed());
    }

    @Override
    protected PathNavigation createNavigation(final Level level) {
        FlyingPathNavigation flyingPathNavigation = new FlyingPathNavigation(this, level);
        flyingPathNavigation.setCanOpenDoors(false);
        flyingPathNavigation.setCanFloat(true);
        flyingPathNavigation.setRequiredPathLength(48.0F);
        return flyingPathNavigation;
    }
}
