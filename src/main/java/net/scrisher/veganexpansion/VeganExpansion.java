package net.scrisher.veganexpansion;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.scrisher.veganexpansion.block.ModBlocks;
import net.scrisher.veganexpansion.creativemodetab.ModCreativeModeTabs;
import net.scrisher.veganexpansion.item.ModItems;
import net.scrisher.veganexpansion.loot.ModLootTableModifiers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VeganExpansion implements ModInitializer {
	public static final String MOD_ID = "veganexpansion";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		LootTableEvents.MODIFY.register(ModLootTableModifiers::modifyLootTables);
	}
}