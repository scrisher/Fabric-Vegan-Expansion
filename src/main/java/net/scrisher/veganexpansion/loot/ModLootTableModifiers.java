package net.scrisher.veganexpansion.loot;

import net.fabricmc.fabric.api.loot.v3.FabricLootTableBuilder;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;
import net.scrisher.veganexpansion.item.ModItems;

//public class ModLootTableModifiers {
//    public static void modifyLootTables(ResourceKey<LootTable> key, FabricLootTableBuilder builder,
//                                        LootTableSource source, HolderLookup.Provider provider) {
//        if(key.identifier().equals(Identifier.withDefaultNamespace("blocks/short_grass"))) {
//            LootPool.Builder poolBuilder = LootPool.lootPool()
//                    .setRolls(ContextIntProviders.exactly(1))
//                    .when(LootItemRandomChanceCondition.randomChance(0.125f))
//                    .add(LootItem.lootTableItem(ModItems.OAT_SEEDS))
//                    .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1))
//                            .build());
//
//            builder.pool(poolBuilder.build());
//        }
//    }
//}

public class ModLootTableModifiers {
    private static final Identifier SHORT_GRASS = Identifier.withDefaultNamespace("blocks/short_grass");

//    public static void modifyLootTables(ResourceKey<LootTable> key, LootTable.Builder tableBuilder,
//                                        LootTableSource source, HolderLookup.Provider registries) {
//        if (key.identifier().equals(SHORT_GRASS)) {
//            tableBuilder.withPool(seedPool(ModItems.OAT_SEEDS));
//            tableBuilder.withPool(seedPool(ModItems.SOY_SEEDS));
//        }
//    }
//
//    private static LootPool.Builder seedPool(Item seeds) {
//        return LootPool.lootPool()
//                .setRolls(ContextIntProviders.exactly(1))
//                .when(LootItemRandomChanceCondition.randomChance(0.125f))
//                .add(LootItem.lootTableItem(seeds))
//                .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1))
//                        .build());
//    }

    public static void modifyLootTables(ResourceKey<LootTable> key, LootTable.Builder tableBuilder,
                                        LootTableSource source, HolderLookup.Provider registries) {
        if (key.identifier().equals(SHORT_GRASS)) {
            Holder<Enchantment> fortune = registries.lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.FORTUNE);
            tableBuilder.withPool(seedPool(ModItems.OAT_SEEDS, fortune));
            tableBuilder.withPool(seedPool(ModItems.SOY_SEEDS, fortune));
            tableBuilder.withPool(seedPool(ModItems.COTTON_SEEDS, fortune));
        }
    }

    private static LootPool.Builder seedPool(Item seeds, Holder<Enchantment> fortune) {
        return LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(0.0417f))
                .add(LootItem.lootTableItem(seeds))
                .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
                .apply(ApplyBonusCount.addUniformBonusCount(fortune, 2));
    }
}