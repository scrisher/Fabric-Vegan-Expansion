package net.scrisher.veganexpansion.datagen.villager;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.scrisher.veganexpansion.VeganExpansion;
import net.scrisher.veganexpansion.item.ModItems;

public class ModVillagerTrades {
    // Farmer
    public static final ResourceKey<VillagerTrade> FARMER_1_SOY_EMERALD = createKey("farmer/1/soy/emerald");
    public static final ResourceKey<VillagerTrade> FARMER_1_OAT_EMERALD = createKey("farmer/1/oat/emerald");

    // Shepherd
//    public static final ResourceKey<VillagerTrade> SHEPHERD_1_COTTON_EMERALD = createKey("shepherd/1/cotton/emerald");

    // Butcher
    public static final ResourceKey<VillagerTrade> BUTCHER_1_TOFU_EMERALD = createKey("butcher/1/tofu/emerald");
    public static final ResourceKey<VillagerTrade> BUTCHER_1_SEITAN_EMERALD = createKey("butcher/1/seitan/emerald");

    // Wandering Trader
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_OAT_SEEDS = createKey("wandering_trader/emerald_oat_seeds");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_SOY_SEEDS = createKey("wandering_trader/emerald_soy_seeds");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_COTTON_SEEDS = createKey("wandering_trader/emerald_cotton_seeds");



    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        // Farmer
        context.register(FARMER_1_SOY_EMERALD, VillagerTrade.builder(
                new TradeCost(ModItems.SOY, 20),
                new ItemStackTemplate(Items.EMERALD),
                16,
                2,
                0.05F)
                .build());
        context.register(FARMER_1_OAT_EMERALD, VillagerTrade.builder(
                        new TradeCost(ModItems.OATS, 20),
                        new ItemStackTemplate(Items.EMERALD),
                        16,
                        2,
                        0.05F)
                .build());

        // Shepherd
//        context.register(SHEPHERD_1_COTTON_EMERALD, VillagerTrade.builder(
//                        new TradeCost(ModItems.COTTON, 20),
//                        new ItemStackTemplate(Items.EMERALD),
//                        16,
//                        2,
//                        0.05F)
//                .build());

        // Butcher
        context.register(BUTCHER_1_TOFU_EMERALD, VillagerTrade.builder(
                        new TradeCost(ModItems.TOFU, 14),
                        new ItemStackTemplate(Items.EMERALD),
                        16,
                        2,
                        0.05F)
                .build());
        context.register(BUTCHER_1_SEITAN_EMERALD, VillagerTrade.builder(
                        new TradeCost(ModItems.SEITAN, 14),
                        new ItemStackTemplate(Items.EMERALD),
                        16,
                        2,
                        0.05F)
                .build());

        // Wandering Trader
        context.register(WANDERING_TRADER_EMERALD_SOY_SEEDS, VillagerTrade.builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(ModItems.SOY_SEEDS),
                        12,
                        1,
                        0.05F)
                .build());

        context.register(WANDERING_TRADER_EMERALD_COTTON_SEEDS, VillagerTrade.builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(ModItems.COTTON_SEEDS),
                        12,
                        1,
                        0.05F)
                .build());

        context.register(WANDERING_TRADER_EMERALD_OAT_SEEDS, VillagerTrade.builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(ModItems.OAT_SEEDS),
                        12,
                        1,
                        0.05F)
                .build());
    }

    private static ResourceKey<VillagerTrade> createKey(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(VeganExpansion.MOD_ID, name));
    }
}