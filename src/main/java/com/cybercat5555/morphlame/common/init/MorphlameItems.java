package com.cybercat5555.morphlame.common.init;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class MorphlameItems {
    private MorphlameItems() {
    }

    public static final TagKey<Item> DEVILMOTH_PACIFIERS = MorphlameBlocks.REGISTRANT.getOrCreateItemRegistrant().tag("devilmoth_pacifiers");

    public static void init() {
        // NO-OP
    }
}
