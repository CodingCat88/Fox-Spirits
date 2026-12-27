package org.arcticquests.dev.fox_spirits.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import org.arcticquests.dev.fox_spirits.init.ModBlocks;
import org.arcticquests.dev.fox_spirits.init.ModItems;
import org.arcticquests.dev.fox_spirits.init.block.SoybeanCropBlock;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.KITSUNE_STATUE);
        blockModelGenerators.createCropBlock(ModBlocks.SOYBEAN_CROP, SoybeanCropBlock.AGE, 0, 1, 2, 3, 4, 5);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.KITSUNE_JEWEL, ModelTemplates.FLAT_ITEM);
    }
}
