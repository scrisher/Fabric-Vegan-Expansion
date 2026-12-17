package net.scrisher.veganexpansion;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import net.scrisher.veganexpansion.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VeganExpansion implements ModInitializer {
	public static final String MOD_ID = "veganexpansion";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
	}
}