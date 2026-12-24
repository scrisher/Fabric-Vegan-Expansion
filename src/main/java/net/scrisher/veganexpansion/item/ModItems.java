package net.scrisher.veganexpansion.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.VillagerFood;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.scrisher.veganexpansion.VeganExpansion;
import net.scrisher.veganexpansion.block.ModBlocks;
import net.scrisher.veganexpansion.food.ModConsumables;
import net.scrisher.veganexpansion.food.ModFoods;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class ModItems {
    // Items
    public static final Item COTTON = registerItem("cotton",
            properties -> new Item(properties
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)));
    public static final Item OATS = registerItem("oats",
            properties -> new Item(properties
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
                    .component(DataComponents.VILLAGER_FOOD, new VillagerFood(1))));
    public static final Item SOY = registerItem("soy",
            properties -> new Item(properties
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
                    .component(DataComponents.VILLAGER_FOOD, new VillagerFood(1))));

    // Crops
    public static final Item COTTON_SEEDS = registerItem("cotton_seeds",
            properties -> new BlockItem(ModBlocks.COTTON_CROP_BLOCK, properties
                    .useItemDescriptionPrefix()
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)));
    public static final Item OAT_SEEDS = registerItem("oat_seeds",
            properties -> new BlockItem(ModBlocks.OAT_CROP_BLOCK, properties
                    .useItemDescriptionPrefix()
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)));
    public static final Item SOY_SEEDS = registerItem("soy_seeds",
            properties -> new BlockItem(ModBlocks.SOY_CROP_BLOCK, properties
                    .useItemDescriptionPrefix()
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)));


    // Leather
    public static final Item APPLE_LEATHER = registerItem("apple_leather", Item::new);
    public static final Item CACTUS_LEATHER = registerItem("cactus_leather", Item::new);
    public static final Item SEAWEED_LEATHER = registerItem("seaweed_leather", Item::new);
    public static final Item MUSHROOM_LEATHER = registerItem("mushroom_leather", Item::new);

    // Food
    public static final Item TOFU = registerItem("tofu", properties -> new Item(properties
            .food(ModFoods.TOFU, ModConsumables.TOFU_CONSUMABLE)
            .compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
            .component(DataComponents.VILLAGER_FOOD, new VillagerFood(4))));
    public static final Item SMOKED_TOFU = registerItem("smoked_tofu", properties -> new Item(properties
            .food(ModFoods.SMOKED_TOFU, ModConsumables.SMOKED_TOFU_CONSUMABLE)
            .compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
            /*.component(DataComponents.VILLAGER_FOOD, new VillagerFood(4))*/));
    public static final Item SEITAN = registerItem("seitan", properties -> new Item(properties
            .food(ModFoods.SEITAN, ModConsumables.SEITAN_CONSUMABLE)
            .compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE)
            .component(DataComponents.VILLAGER_FOOD, new VillagerFood(4))));

    // Drink
    public static final Item OAT_MILK = registerItem("oat_milk", properties -> new Item(properties
            .stacksTo(1)
            .craftRemainder(Items.BUCKET)
            .usingConvertsTo(Items.BUCKET)
            .component(DataComponents.CONSUMABLE, ModConsumables.OAT_MILK_CONSUMABLE)));
    public static final Item SOY_MILK = registerItem("soy_milk", properties -> new Item(properties
            .stacksTo(1)
            .craftRemainder(Items.BUCKET)
            .usingConvertsTo(Items.BUCKET)
            .component(DataComponents.CONSUMABLE, ModConsumables.SOY_MILK_CONSUMABLE)));
    public static final Item SOY_OIL = registerItem("soy_oil", properties -> new HoneycombItem(properties
            .food(ModFoods.SOY_OIL, ModConsumables.SOY_OIL_CONSUMABLE)
            .stacksTo(16)
            .craftRemainder(Items.GLASS_BOTTLE)
            .usingConvertsTo(Items.GLASS_BOTTLE)
            .component(DataComponents.CONSUMABLE, ModConsumables.SOY_OIL_CONSUMABLE)));



    public static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name)))));
    }

    public static void registerModItems() {
        VeganExpansion.LOGGER.info("Registering ModItems for " + VeganExpansion.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(OAT_SEEDS));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(OATS));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(OAT_MILK));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(SOY_SEEDS));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(SOY));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(SOY_MILK));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(SOY_OIL));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(COTTON_SEEDS));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(COTTON));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(TOFU));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(SMOKED_TOFU));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(SEITAN));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(APPLE_LEATHER));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(CACTUS_LEATHER));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(SEAWEED_LEATHER));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> output.accept(MUSHROOM_LEATHER));
    }
}