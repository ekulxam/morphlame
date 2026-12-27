package com.cybercat5555.morphlame.common.entity.operation;

import com.cybercat5555.morphlame.common.entity.DevilmothEntity;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.world.level.pathfinder.Path;

import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class LightSourceSensor extends Sensor<Mob> {
    private static final int CACHE_TIMEOUT = 200;
    private static final int BATCH_SIZE = 10000;
    private static final int RATE = 40;
    private final Long2LongMap batchCache = new Long2LongOpenHashMap();
    private int triedCount;
    private long lastUpdate;

    public LightSourceSensor() {
        super(RATE);
    }

    @Override
    protected void doTick(ServerLevel level, Mob body) {
        this.triedCount = 0;
        this.lastUpdate = level.getGameTime() + level.getRandom().nextInt(RATE);
        Predicate<BlockPos> cacheTest = pos -> {
            long key = pos.asLong();
            if (this.batchCache.containsKey(key)) {
                return false;
            }

            if (++this.triedCount >= BATCH_SIZE) {
                return false;
            }

            this.batchCache.put(key, this.lastUpdate + CACHE_TIMEOUT);
            return true;
        };
        Set<BlockPos> positions = BlockPos.betweenClosedStream(body.getBoundingBox().inflate(20))
                .filter(cacheTest)
                .filter(pos -> level.getBlockState(pos).getLightEmission() >= LightEngine.MAX_LEVEL)
                .collect(Collectors.toSet())
                .stream()
                .map(BlockPos::immutable)
                .collect(Collectors.toSet());
        Path path = body.getNavigation().createPath(positions, 32);
        if (path != null && path.canReach()) {
            BlockPos targetPos = path.getTarget();
            body.getBrain().setMemory(DevilmothEntity.LIGHT, targetPos);
        } else if (this.triedCount < BATCH_SIZE) {
            this.batchCache.long2LongEntrySet().removeIf(entry -> entry.getLongValue() < this.lastUpdate);
        }
    }

    @Override
    public Set<MemoryModuleType<?>> requires() {
        return Set.of(DevilmothEntity.LIGHT);
    }
}
