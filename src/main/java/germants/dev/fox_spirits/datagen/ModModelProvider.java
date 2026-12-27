package germants.dev.fox_spirits.datagen;

import germants.dev.fox_spirits.init.block.PaperLanternBlock;
import germants.dev.fox_spirits.init.block.StoneLanternBlock;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import germants.dev.fox_spirits.init.ModBlocks;
import germants.dev.fox_spirits.init.ModItems;
import germants.dev.fox_spirits.init.block.SoybeanCropBlock;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createNonTemplateHorizontalBlock(ModBlocks.KITSUNE_STATUE);
        blockModelGenerators.createCropBlock(ModBlocks.SOYBEAN_CROP, SoybeanCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);

        Identifier paperLampOffIdentifier = TexturedModel.CUBE.create(ModBlocks.PAPER_LANTERN, blockModelGenerators.modelOutput);
        Identifier paperampOnIdentifier = blockModelGenerators.createSuffixedVariant(ModBlocks.PAPER_LANTERN, "_on", ModelTemplates.CUBE_ALL, TextureMapping::cube);
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.PAPER_LANTERN)
                .with(BlockModelGenerators.createBooleanModelDispatch(PaperLanternBlock.CLICKED,
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(paperampOnIdentifier)).build()),
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(paperLampOffIdentifier)).build()))));

        Identifier stoneLampOffIdentifier = TexturedModel.CUBE.create(ModBlocks.STONE_LANTERN, blockModelGenerators.modelOutput);
        Identifier stoneLampOnIdentifier = blockModelGenerators.createSuffixedVariant(ModBlocks.STONE_LANTERN, "_on", ModelTemplates.CUBE_ALL, TextureMapping::cube);
        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.STONE_LANTERN)
                .with(BlockModelGenerators.createBooleanModelDispatch(StoneLanternBlock.CLICKED,
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(stoneLampOnIdentifier)).build()),
                        new MultiVariant(WeightedList.<Variant>builder().add(new Variant(stoneLampOffIdentifier)).build()))));
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.KITSUNE_JEWEL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TOFU, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FRIED_TOFU, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SOY_MILK, ModelTemplates.FLAT_ITEM);
    }
}
