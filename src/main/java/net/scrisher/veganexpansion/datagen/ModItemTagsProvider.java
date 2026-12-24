package net.scrisher.veganexpansion.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.scrisher.veganexpansion.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        builder(ItemTags.VILLAGER_PLANTABLE_SEEDS)
//                .add(ModItems.COTTON_SEEDS.builtInRegistryHolder().key())
                .add(ModItems.OAT_SEEDS.builtInRegistryHolder().key())
                .add(ModItems.SOY_SEEDS.builtInRegistryHolder().key());

        builder(ItemTags.VILLAGER_PICKS_UP)
//                .add(ModItems.COTTON_SEEDS.builtInRegistryHolder().key())
//                .add(ModItems.COTTON.builtInRegistryHolder().key())
                .add(ModItems.OAT_SEEDS.builtInRegistryHolder().key())
                .add(ModItems.OATS.builtInRegistryHolder().key())
                .add(ModItems.SOY_SEEDS.builtInRegistryHolder().key())
                .add(ModItems.SOY.builtInRegistryHolder().key());

        builder(ItemTags.CHICKEN_FOOD)
                .add(ModItems.OAT_SEEDS.builtInRegistryHolder().key())
                .add(ModItems.SOY_SEEDS.builtInRegistryHolder().key());

        builder(ItemTags.PARROT_FOOD)
                .add(ModItems.OAT_SEEDS.builtInRegistryHolder().key())
                .add(ModItems.SOY_SEEDS.builtInRegistryHolder().key());
    }
}