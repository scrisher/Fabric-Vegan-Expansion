package net.scrisher.veganexpansion.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.scrisher.veganexpansion.block.ModBlocks;
import net.scrisher.veganexpansion.block.custom.CottonCropBlock;
import net.scrisher.veganexpansion.block.custom.OatCropBlock;
import net.scrisher.veganexpansion.block.custom.SoyCropBlock;
import net.scrisher.veganexpansion.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.VEGAN_BLOCK);
        blockModelGenerators.createCropBlock(ModBlocks.COTTON_CROP_BLOCK, CottonCropBlock.AGE, 0, 1, 2, 3, 4, 5);
        blockModelGenerators.createCropBlock(ModBlocks.SOY_CROP_BLOCK, SoyCropBlock.AGE, 0, 1, 2, 3, 4, 5);
        blockModelGenerators.createCropBlock(ModBlocks.OAT_CROP_BLOCK, OatCropBlock.AGE, 0, 1, 2, 3, 4, 5);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.OATS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OAT_MILK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SOY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SOY_MILK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SOY_OIL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COTTON, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TOFU, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SMOKED_TOFU, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SEITAN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.APPLE_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CACTUS_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SEAWEED_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MUSHROOM_LEATHER, ModelTemplates.FLAT_ITEM);

    }
}