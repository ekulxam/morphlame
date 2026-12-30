package com.cybercat5555.morphlame.common.init;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import survivalblock.atmosphere.registrar.delayed.DelayedItemRegistrant;

public final class MorphlameItems {
    private MorphlameItems() {
    }

    public static final TagKey<Item> DEVILMOTH_PACIFIERS;

    public static void init() {
        // NO-OP
    }

    static {
        DelayedItemRegistrant registrant = MorphlameBlocks.REGISTRANT.getOrCreateItemRegistrant();
        DEVILMOTH_PACIFIERS = registrant.tag("devilmoth_pacifiers");
    }
}
