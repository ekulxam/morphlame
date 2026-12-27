package com.cybercat5555.morphlame.common.init;

import com.cybercat5555.morphlame.common.Morphlame;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import survivalblock.atmosphere.registrar.ItemRegistrant;

public final class MorphlameItems {
    private MorphlameItems() {
    }

    public static final TagKey<Item> DEVILMOTH_PACIFIERS = new ItemRegistrant(Morphlame.MOD_ID).tag("devilmoth_pacifiers");
}
