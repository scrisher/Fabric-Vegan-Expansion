package net.scrisher.veganexpansion.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.scrisher.veganexpansion.VeganExpansion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class ModItems {

    public static final Item OAT_SEEDS = registerItem("oat_seeds", Item::new);
    public static final Item OATS = registerItem("oats", Item::new);
    public static final Item OAT_MILK = registerItem("oat_milk", Item::new);
    public static final Item SOY_SEEDS = registerItem("soy_seeds", Item::new);
    public static final Item SOY = registerItem("soy", Item::new);
    public static final Item SOY_MILK = registerItem("soy_milk", Item::new);
    public static final Item SOY_OIL = registerItem("soy_oil", Item::new);
    public static final Item COTTON_SEEDS = registerItem("cotton_seeds", Item::new);
    public static final Item COTTON = registerItem("cotton", Item::new);
    public static final Item TOFU = registerItem("tofu", Item::new);
    public static final Item SMOKED_TOFU = registerItem("smoked_tofu", Item::new);
    public static final Item SEITAN = registerItem("seitan", Item::new);

    public static final Item APPLE_LEATHER = registerItem("apple_leather", Item::new);
    public static final Item CACTUS_LEATHER = registerItem("cactus_leather", Item::new);
    public static final Item SEAWEED_LEATHER = registerItem("seaweed_leather", Item::new);
    public static final Item MUSHROOM_LEATHER = registerItem("mushroom_leather", Item::new);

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