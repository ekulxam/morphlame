package com.cybercat5555.morphlame.client.datagen;

import com.cybercat5555.morphlame.common.init.MorphlameBlocks;
import com.cybercat5555.morphlame.common.init.MorphlameItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public final class MorphlameTagProviders {
    private MorphlameTagProviders() {
    }

    public static class MorphlameBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
        public MorphlameBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
            super(output, registryLookupFuture);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            this.builder(MorphlameBlocks.PERMANENT_DEVILMOTH_ATTRACTORS);
        }
    }

    public static class MorphlameEntityTypeTagProvider extends FabricTagsProvider.EntityTypeTagsProvider {
        public MorphlameEntityTypeTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
            super(output, registryLookupFuture);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {

        }
    }

    public static class MorphlameItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
        public MorphlameItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture, @Nullable BlockTagsProvider blockTagsProvider) {
            super(output, registryLookupFuture, blockTagsProvider);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            this.builder(MorphlameItems.DEVILMOTH_PACIFIERS)
                    .add(BlockItemIds.TORCH)
                    .add(BlockItemIds.SOUL_TORCH)
                    .add(BlockItemIds.COPPER_TORCH)
                    .add(BlockItemIds.LANTERN)
                    .add(BlockItemIds.SOUL_LANTERN)
                    .addAllBlockItems(BlockItemIds.COPPER_LANTERN)
                    .add(BlockItemIds.JACK_O_LANTERN)
                    .add(BlockItemIds.SEA_LANTERN)
                    .add(BlockItemIds.GLOWSTONE)
                    .add(BlockItemIds.SHROOMLIGHT);
        }
    }
}
