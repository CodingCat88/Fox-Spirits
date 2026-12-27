package germants.dev.fox_spirits.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import germants.dev.fox_spirits.init.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.KITSUNE_STATUE.properties().blockId())
                .add(ModBlocks.STONE_LANTERN.properties().blockId());

        builder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.KITSUNE_STATUE.properties().blockId())
                .add(ModBlocks.STONE_LANTERN.properties().blockId());


        tag(BlockTags.CROPS)
                .add(ModBlocks.getRK(ModBlocks.SOYBEAN_CROP));
        tag(BlockTags.MAINTAINS_FARMLAND)
                .add(ModBlocks.getRK(ModBlocks.SOYBEAN_CROP));
        tag(BlockTags.WASHED_AWAY_BY_FLUIDS)
                .add(ModBlocks.getRK(ModBlocks.SOYBEAN_CROP));
    }
}
