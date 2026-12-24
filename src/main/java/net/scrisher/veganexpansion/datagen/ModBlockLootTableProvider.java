package net.scrisher.veganexpansion.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.advancements.predicates.BlockPredicate;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.scrisher.veganexpansion.block.ModBlocks;
import net.scrisher.veganexpansion.block.custom.CottonCropBlock;
import net.scrisher.veganexpansion.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {

    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.VEGAN_BLOCK);

        this.add(ModBlocks.COTTON_CROP_BLOCK, this.createCropDrops(
                ModBlocks.COTTON_CROP_BLOCK, ModItems.COTTON, ModItems.COTTON_SEEDS,
                () -> new MatchBlock(
                        BlockPredicate.Builder.block()
                                .of(BuiltInRegistries.BLOCK, ModBlocks.COTTON_CROP_BLOCK)
                                .setProperties(StatePropertiesPredicate.Builder.properties()
                                        .hasProperty(CottonCropBlock.AGE, CottonCropBlock.MAX_AGE))
                                .build())));
        this.add(ModBlocks.SOY_CROP_BLOCK, this.createCropDrops(
                ModBlocks.SOY_CROP_BLOCK, ModItems.SOY, ModItems.SOY_SEEDS,
                () -> new MatchBlock(
                        BlockPredicate.Builder.block()
                                .of(BuiltInRegistries.BLOCK, ModBlocks.SOY_CROP_BLOCK)
                                .setProperties(StatePropertiesPredicate.Builder.properties()
                                        .hasProperty(CottonCropBlock.AGE, CottonCropBlock.MAX_AGE))
                                .build())));
        this.add(ModBlocks.OAT_CROP_BLOCK, this.createCropDrops(
                ModBlocks.OAT_CROP_BLOCK, ModItems.OATS, ModItems.OAT_SEEDS,
                () -> new MatchBlock(
                        BlockPredicate.Builder.block()
                                .of(BuiltInRegistries.BLOCK, ModBlocks.OAT_CROP_BLOCK)
                                .setProperties(StatePropertiesPredicate.Builder.properties()
                                        .hasProperty(CottonCropBlock.AGE, CottonCropBlock.MAX_AGE))
                                .build())));
    }
}