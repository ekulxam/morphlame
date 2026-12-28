package com.cybercat5555.morphlame.common.entity.operation;

import com.cybercat5555.morphlame.common.entity.DevilmothEntity;
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.ActivityData;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.*;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.level.lighting.LightEngine;

import java.util.List;
import java.util.Optional;

public class DevilmothAi {
    public static List<ActivityData<DevilmothEntity>> getActivities() {
        return List.of(initCoreActivity(), initIdleActivity());
    }

    private static ActivityData<DevilmothEntity> initCoreActivity() {
        return ActivityData.create(
                Activity.CORE,
                0,
                ImmutableList.of(
                        new Swim<>(0.8F),
                        new AnimalPanic<>(2.5F),
                        new LookAtTargetSink(45, 90),
                        new MoveToTargetSink()
                )
        );
    }

    private static ActivityData<DevilmothEntity> initIdleActivity() {
        return ActivityData.create(
                Activity.IDLE,
                0,
                ImmutableList.of(
                        StayCloseToTarget.create(DevilmothAi::getTargetPosition, _ -> true, 1, 4, 2.25F),
                        SetEntityLookTargetSometimes.create(6.0F, UniformInt.of(30, 60)),
                        new RunOne<>(ImmutableList.of(Pair.of(RandomStroll.fly(1.0F), 2), Pair.of(SetWalkTargetFromLookTarget.create(1.0F, 3), 2)))
                )
        );
    }

    private static Optional<PositionTracker> getTargetPosition(final LivingEntity allay) {
        Brain<?> brain = allay.getBrain();
        Optional<BlockPos> lightPos = brain.getMemory(DevilmothEntity.LIGHT);
        if (lightPos.isPresent()) {
            BlockPos blockPos = lightPos.get();
            if (allay.level().getBlockState(blockPos).getLightEmission() >= LightEngine.MAX_LEVEL) {
                return Optional.of(new BlockPosTracker(lightPos.get()));
            }
            brain.eraseMemory(DevilmothEntity.LIGHT);
        }
        if (allay instanceof DevilmothEntity devilmoth && devilmoth.isNeutral()) {
            return Optional.empty();
        }
        return brain.getMemory(MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER).map(player -> new EntityTracker(player, true));
    }

    public static void updateActivity(final DevilmothEntity body) {
        body.getBrain().setActiveActivityToFirstValid(ImmutableList.of(Activity.IDLE));
    }
}
