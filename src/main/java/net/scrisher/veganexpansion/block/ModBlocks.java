package net.scrisher.veganexpansion.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.scrisher.veganexpansion.VeganExpansion;
import net.scrisher.veganexpansion.block.custom.CottonCropBlock;
import net.scrisher.veganexpansion.block.custom.OatCropBlock;
import net.scrisher.veganexpansion.block.custom.SoyCropBlock;

import java.util.function.Function;

public class ModBlocks {
    // Test Block
    public static final Block VEGAN_BLOCK = registerBlock("vegan_block",
            properties -> new Block(properties.strength(12.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.BAMBOO)));

    // Crop Blocks
    public static final Block COTTON_CROP_BLOCK = registerBlockWithoutBlockItem("cotton_crop_block",
            properties -> new CottonCropBlock(properties
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .pushReaction(PushReaction.POPPED)
                    .sound(SoundType.CROP)));
    public static final Block SOY_CROP_BLOCK = registerBlockWithoutBlockItem("soy_crop_block",
            properties -> new SoyCropBlock(properties
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .pushReaction(PushReaction.POPPED)
                    .sound(SoundType.CROP)));
    public static final Block OAT_CROP_BLOCK = registerBlockWithoutBlockItem("oat_crop_block",
            properties -> new OatCropBlock(properties
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .pushReaction(PushReaction.POPPED)
                    .sound(SoundType.CROP)));



    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name), toRegister);
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        VeganExpansion.LOGGER.info("Registering ModBlocks " + VeganExpansion.MOD_ID);
    }
}
