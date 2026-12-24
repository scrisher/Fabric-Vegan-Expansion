package net.scrisher.veganexpansion.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.scrisher.veganexpansion.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.VEGAN_BLOCK.properties().blockId());

        builder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.VEGAN_BLOCK.properties().blockId());

        builder(BlockTags.CROPS)
                .add(ModBlocks.COTTON_CROP_BLOCK.properties().blockId())
                .add(ModBlocks.SOY_CROP_BLOCK.properties().blockId())
                .add(ModBlocks.OAT_CROP_BLOCK.properties().blockId());

        builder(BlockTags.MAINTAINS_FARMLAND)
                .add(ModBlocks.COTTON_CROP_BLOCK.properties().blockId())
                .add(ModBlocks.SOY_CROP_BLOCK.properties().blockId())
                .add(ModBlocks.OAT_CROP_BLOCK.properties().blockId());

        builder(BlockTags.WASHED_AWAY_BY_FLUIDS)
                .add(ModBlocks.COTTON_CROP_BLOCK.properties().blockId())
                .add(ModBlocks.SOY_CROP_BLOCK.properties().blockId())
                .add(ModBlocks.OAT_CROP_BLOCK.properties().blockId());
    }
}