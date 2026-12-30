package com.cybercat5555.morphlame.client.datagen;

import com.cybercat5555.morphlame.common.init.MorphlameBlocks;
import com.cybercat5555.morphlame.common.init.MorphlameEntityTypes;
import com.cybercat5555.morphlame.common.init.MorphlameItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class MorphlameEnUsLangProvider extends FabricLanguageProvider {
    protected MorphlameEnUsLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        translationBuilder.add(MorphlameBlocks.ODD_STATUE.getBlock(), "Odd Statue");
        translationBuilder.add(MorphlameBlocks.PERMANENT_DEVILMOTH_ATTRACTORS, "Permanent Devilmoth Attractors");
        translationBuilder.add(MorphlameItems.DEVILMOTH_PACIFIERS, "Devilmoth Pacifiers");
        translationBuilder.add(MorphlameEntityTypes.DEVILMOTH, "Devilmoth");
        translationBuilder.add("death.attack.morphlame.devilmoth_sting", "%1$s was swarmed to death");
        translationBuilder.add("death.attack.morphlame.devilmoth_sting.player", "%1$s was swarmed to death by %2$s");
        translationBuilder.add("death.attack.morphlame.devilmoth_sting.item", "%1$s was swarmed to death by %2$s using %3$s");
    }
}
