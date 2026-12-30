package com.cybercat5555.morphlame.common.entity;

import com.cybercat5555.morphlame.common.Morphlame;
import com.cybercat5555.morphlame.common.entity.operation.DevilmothAi;
import com.cybercat5555.morphlame.common.entity.operation.LightSourceSensor;
import com.cybercat5555.morphlame.common.init.MorphlameAttachments;
import com.cybercat5555.morphlame.common.init.MorphlameDamageTypes;
import com.cybercat5555.morphlame.common.init.MorphlameItems;
import com.cybercat5555.morphlame.common.init.MorphlameParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Optional;

public class DevilmothEntity extends Monster {
    public static final MemoryModuleType<BlockPos> LIGHT = Registry.register(
            BuiltInRegistries.MEMORY_MODULE_TYPE,
            Morphlame.id("light"),
            new MemoryModuleType<>(Optional.of(BlockPos.CODEC))
    );

    public static final SensorType<LightSourceSensor> LIGHT_SOURCE = Registry.register(
            BuiltInRegistries.SENSOR_TYPE,
            Morphlame.id("light_source"),
            new SensorType<>(LightSourceSensor::new)
    );

    @SuppressWarnings("deprecation")
    private static final Brain.Provider<DevilmothEntity> BRAIN_PROVIDER = Brain.provider(
            List.of(MemoryModuleType.ATTACK_TARGET, LIGHT, MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER),
            List.of(SensorType.NEAREST_PLAYERS, LIGHT_SOURCE),
            _ -> DevilmothAi.getActivities()
    );

    public DevilmothEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl<>(this, 40, false);
    }

    @Override
    public void tick() {
        super.tick();
        Level world = this.level();
        if (!(world instanceof ServerLevel serverWorld)) {
            this.introduceParticles(world);
        } else {
            if (this.hasEffect(MobEffects.FIRE_RESISTANCE)) {
                this.removeEffect(MobEffects.FIRE_RESISTANCE);
            }
            if (serverWorld.getLightEngine().getLayerListener(LightLayer.BLOCK).getLightValue(this.blockPosition()) >= LightEngine.MAX_LEVEL - 3) {
                this.igniteForSeconds(2);
            }
            if (!this.isNeutral()) {
                Optional<Player> target = this.getBrain().getMemory(MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER);
                if (target.isPresent()) {
                    Player player = target.get();
                    double squaredDistance = player.getEyePosition().distanceToSqr(this.getEyePosition());
                    if (squaredDistance < 9 && !this.shouldPacify(player)) {
                        MorphlameAttachments.buildupSteal(player);
                        if (squaredDistance < 5 && MorphlameAttachments.getSwarmLevel(player) == MorphlameAttachments.MAX_SWARM_LEVELS) {
                            player.hurtServer(
                                    serverWorld,
                                    new DamageSource(serverWorld.registryAccess().getOrThrow(MorphlameDamageTypes.DEVILMOTH_STING), this),
                                    (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE)
                            );
                        }
                    }
                }
            }
        }
    }

    protected void introduceParticles(Level world) {
        Vec3 origin = this.getEyePosition();
        double widthFactor = this.getBbWidth() / 2;
        double heightFactor = this.getBbHeight() / 2;
        List<SimpleParticleType> set = this.isOnFire() ? MorphlameParticleTypes.BURNING_MOTH : MorphlameParticleTypes.MOTH;
        for (int i = 0; i < this.random.nextIntBetweenInclusive(2, 6); i++) {
            world.addParticle(
                    Util.getRandom(set, this.random),
                    origin.x + this.random.nextGaussian() * widthFactor * 0.6,
                    origin.y + this.random.nextGaussian() * heightFactor * 0.6,
                    origin.z + this.random.nextGaussian() * widthFactor * 0.6,
                    this.random.nextGaussian() * widthFactor,
                    this.random.nextGaussian() * heightFactor,
                    this.random.nextGaussian() * widthFactor
            );
        }
        if (this.hurtTime > 0 || this.deathTime > 0) {
            for (int i = 0; i < this.random.nextIntBetweenInclusive(1, 3); i++) {
                world.addParticle(
                        new DustParticleOptions(0xFF363232, this.random.nextFloat() + 0.5F),
                        origin.x + this.random.nextGaussian() * widthFactor,
                        origin.y + this.random.nextGaussian() * heightFactor,
                        origin.z + this.random.nextGaussian() * widthFactor,
                        this.random.nextGaussian() * widthFactor,
                        this.random.nextGaussian() * heightFactor,
                        this.random.nextGaussian() * widthFactor
                );
            }
        }
    }

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public boolean shouldPacify(Player player) {
        return player.getMainHandItem().is(MorphlameItems.DEVILMOTH_PACIFIERS)
                || player.getOffhandItem().is(MorphlameItems.DEVILMOTH_PACIFIERS);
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

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader levelReader) {
        return 0.0F;
    }

    @Override
    public boolean displayFireAnimation() {
        return false;
    }

    @Override
    protected Brain<DevilmothEntity> makeBrain(final Brain.Packed packedBrain) {
        return BRAIN_PROVIDER.makeBrain(this, packedBrain);
    }

    @Override
    public Brain<DevilmothEntity> getBrain() {
        //noinspection unchecked
        return (Brain<DevilmothEntity>) super.getBrain();
    }

    @Override
    protected void customServerAiStep(final ServerLevel level) {
        ProfilerFiller profiler = Profiler.get();
        profiler.push("devilmothBrain");
        this.getBrain().tick(level, this);
        profiler.pop();
        profiler.push("devilmothActivityUpdate");
        DevilmothAi.updateActivity(this);
        profiler.pop();
        super.customServerAiStep(level);
    }

    @Override
    protected void playStepSound(final BlockPos pos, final BlockState blockState) {
    }

    @Override
    protected void checkFallDamage(final boolean onGround, final BlockState onState, final BlockPos pos) {
    }

    public boolean isNeutral() {
        return this.isOnFire() || this.getBrain().getMemory(LIGHT).isPresent();
    }
}
