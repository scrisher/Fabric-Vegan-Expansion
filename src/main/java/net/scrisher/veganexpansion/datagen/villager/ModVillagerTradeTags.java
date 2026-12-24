package net.scrisher.veganexpansion.datagen.villager;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.concurrent.CompletableFuture;

public class ModVillagerTradeTags extends FabricTagsProvider<VillagerTrade> {
    public ModVillagerTradeTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        getOrCreateRawBuilder(VillagerTradeTags.FARMER_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.FARMER_1_SOY_EMERALD.identifier()));
        getOrCreateRawBuilder(VillagerTradeTags.FARMER_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.FARMER_1_OAT_EMERALD.identifier()));
//        getOrCreateRawBuilder(VillagerTradeTags.SHEPHERD_LEVEL_1)
//                .add(TagEntry.element(ModVillagerTrades.SHEPHERD_1_COTTON_EMERALD.identifier()));
        getOrCreateRawBuilder(VillagerTradeTags.BUTCHER_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.BUTCHER_1_TOFU_EMERALD.identifier()));
        getOrCreateRawBuilder(VillagerTradeTags.BUTCHER_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.BUTCHER_1_SEITAN_EMERALD.identifier()));
    }
}