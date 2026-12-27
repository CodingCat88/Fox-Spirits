package org.arcticquests.dev.fox_spirits;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.arcticquests.dev.fox_spirits.datagen.ModBlockLootTableProvider;
import org.arcticquests.dev.fox_spirits.datagen.ModBlockTagsProvider;
import org.arcticquests.dev.fox_spirits.datagen.ModModelProvider;
import org.arcticquests.dev.fox_spirits.datagen.ModRecipeProvider;

public class FoxSpiritsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
	}
}
