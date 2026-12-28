package com.cybercat5555.morphlame.common;

import com.cybercat5555.morphlame.common.init.MorphlameAttachments;
import com.cybercat5555.morphlame.common.init.MorphlameBlocks;
import com.cybercat5555.morphlame.common.init.MorphlameEntityTypes;
import com.cybercat5555.morphlame.common.init.MorphlameItems;
import com.cybercat5555.morphlame.common.init.MorphlameParticleTypes;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Morphlame implements ModInitializer {
	public static final String MOD_ID = "morphlame";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        MorphlameBlocks.init();
        MorphlameEntityTypes.init();
        MorphlameParticleTypes.init();
        MorphlameAttachments.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
