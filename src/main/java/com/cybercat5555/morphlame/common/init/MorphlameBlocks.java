package com.cybercat5555.morphlame.common.init;

import com.cybercat5555.morphlame.common.Morphlame;
import com.cybercat5555.morphlame.common.block.OddStatueBlock;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import survivalblock.atmosphere.registrar.annotation.ConstructBlock;
import survivalblock.atmosphere.registrar.annotation.ConstructItem;
import survivalblock.atmosphere.registrar.delayed.DelayedBlockRegistrant;
import survivalblock.atmosphere.registrar.wrapper.BlockPresenter;

public final class MorphlameBlocks {
    private MorphlameBlocks() {
    }

    public static final DelayedBlockRegistrant REGISTRANT = new DelayedBlockRegistrant(Morphlame.MOD_ID);

    public static final TagKey<Block> PERMANENT_DEVILMOTH_ATTRACTORS = REGISTRANT.tag("permanent_devilmoth_attractors");

    @ConstructBlock
    @ConstructItem
    public static final BlockPresenter<OddStatueBlock> ODD_STATUE = REGISTRANT.registerAndPresent(OddStatueBlock::new, BlockBehaviour.Properties.of());

    public static void init() {
        MorphlameItems.init();
        REGISTRANT.consumeAll();
    }
}
