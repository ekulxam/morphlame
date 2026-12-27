package com.cybercat5555.morphlame.common.block;

import com.cybercat5555.morphlame.common.Morphlame;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.redstone.Orientation;
import org.jspecify.annotations.Nullable;

public class OddStatueBlock extends Block {
    public OddStatueBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        super.neighborChanged(state, level, pos, block, orientation, movedByPiston);
        BlockPos up = pos.above();
        BlockState above = level.getBlockState(up);
        if (above.is(Blocks.SOUL_LANTERN) && !above.getValue(LanternBlock.HANGING) && !above.getValue(LanternBlock.WATERLOGGED)) {
            Morphlame.LOGGER.info("Commencing an interesting thing");
            level.destroyBlock(pos, false);
            level.destroyBlock(up, false);
        }
    }
}
