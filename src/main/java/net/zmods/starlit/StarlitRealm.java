package net.zmods.starlit;

import net.fabricmc.api.ModInitializer;
import net.zmods.starlit.block.GenericBlocks;
import net.zmods.starlit.item.GenericItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StarlitRealm implements ModInitializer {
	public static final String MODID = "starlit";
	public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

	@Override
	public void onInitialize() {
		LOGGER.info("Starlit Initialized");
		GenericItems.registerItems();
		GenericBlocks.registerBlocks();
	}

}