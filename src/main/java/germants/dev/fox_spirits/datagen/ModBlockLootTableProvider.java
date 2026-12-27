package germants.dev.fox_spirits.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import germants.dev.fox_spirits.init.ModBlocks;
import germants.dev.fox_spirits.init.ModItems;
import germants.dev.fox_spirits.init.block.SoybeanCropBlock;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

        dropSelf(ModBlocks.KITSUNE_STATUE);
        dropSelf(ModBlocks.PAPER_LANTERN);
        dropSelf(ModBlocks.STONE_LANTERN);

        this.add(ModBlocks.SOYBEAN_CROP, this.createCropDrops(ModBlocks.SOYBEAN_CROP, ModItems.SOYBEAN, ModItems.SOYBEAN,
                MatchBlock.blockMatches(
                        this.blocks,
                        ModBlocks.SOYBEAN_CROP,
                        StatePropertiesPredicate.Builder.properties()
                                .hasProperty(SoybeanCropBlock.AGE, SoybeanCropBlock.MAX_AGE)
                )
        ));
    }
}
