package com.cybercat5555.morphlame.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;

public class MorphlameDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        FabricTagsProvider.BlockTagsProvider blockTagProvider = pack.addProvider(MorphlameTagProviders.MorphlameBlockTagProvider::new);
        pack.addProvider(MorphlameTagProviders.MorphlameEntityTypeTagProvider::new);
        pack.addProvider((output, registries) -> new MorphlameTagProviders.MorphlameItemTagProvider(output, registries, blockTagProvider));
	}
}
