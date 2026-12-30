package com.cybercat5555.morphlame.client.datagen;

import com.cybercat5555.morphlame.common.init.MorphlameDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.RegistrySetBuilder;

public class MorphlameDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        FabricTagsProvider.BlockTagsProvider blockTagProvider = pack.addProvider(MorphlameTagProviders.MorphlameBlockTagProvider::new);
        pack.addProvider(MorphlameTagProviders.MorphlameDamageTypeTagProvider::new);
        pack.addProvider(MorphlameTagProviders.MorphlameEntityTypeTagProvider::new);
        pack.addProvider((output, registries) -> new MorphlameTagProviders.MorphlameItemTagProvider(output, registries, blockTagProvider));
        pack.addProvider(MorphlameEnUsLangProvider::new);
        pack.addProvider(MorphlameDynamicRegistriesProvider::new);
	}

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        MorphlameDamageTypes.REGISTRANT.bootstrap(registryBuilder);
    }
}
