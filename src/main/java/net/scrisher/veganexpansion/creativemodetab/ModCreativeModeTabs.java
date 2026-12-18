package net.scrisher.veganexpansion.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.scrisher.veganexpansion.VeganExpansion;
import net.scrisher.veganexpansion.block.ModBlocks;
import net.scrisher.veganexpansion.item.ModItems;

public class ModCreativeModeTabs {
    public static final CreativeModeTab VEGAN_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
    Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, "vegan_items"),
    FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.OATS))
            .title(Component.translatable("creativemodetab.veganexpansion.vegan_items"))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.APPLE_LEATHER);
                output.accept(ModItems.CACTUS_LEATHER);
                output.accept(ModItems.COTTON);
                output.accept(ModItems.COTTON_SEEDS);
                output.accept(ModItems.MUSHROOM_LEATHER);
                output.accept(ModItems.OAT_MILK);
                output.accept(ModItems.OAT_SEEDS);
                output.accept(ModItems.OATS);
                output.accept(ModItems.SEAWEED_LEATHER);
                output.accept(ModItems.SEITAN);
                output.accept(ModItems.SMOKED_TOFU);
                output.accept(ModItems.SOY);
                output.accept(ModItems.SOY_MILK);
                output.accept(ModItems.SOY_OIL);
                output.accept(ModItems.SOY_SEEDS);
                output.accept(ModItems.TOFU);


            }).build());

    public static final CreativeModeTab VEGAN_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
    Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, "vegan_blocks"),
    FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.VEGAN_BLOCK))
            .title(Component.translatable("creativemodetab.veganexpansion.vegan_blocks"))
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.VEGAN_BLOCK);


            }).build());



    public static void registerModCreativeModeTabs() {
        VeganExpansion.LOGGER.info("Registering ModItems for " + VeganExpansion.MOD_ID);
    }
}
