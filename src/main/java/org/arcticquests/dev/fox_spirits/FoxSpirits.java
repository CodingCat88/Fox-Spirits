package org.arcticquests.dev.fox_spirits;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.arcticquests.dev.fox_spirits.init.ModCreativeTabs;
import org.arcticquests.dev.fox_spirits.init.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FoxSpirits implements ModInitializer {
	public static final String MOD_ID = "fox_spirits";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeTabs.init();
		ModItems.init();
		LOGGER.info("Hello ModFest!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
