package germants.dev.fox_spirits.init;

import germants.dev.fox_spirits.init.block.PaperLanternBlock;
import germants.dev.fox_spirits.init.block.StoneLanternBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import germants.dev.fox_spirits.FoxSpirits;
import germants.dev.fox_spirits.init.block.KitsuneStatue;
import germants.dev.fox_spirits.init.block.SoybeanCropBlock;

import java.util.function.Function;

public class ModBlocks {

    public static final Block KITSUNE_STATUE = registerBlock("kitsune_statue",
            properties -> new KitsuneStatue(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.STONE).noOcclusion()));

    public static final Block SOYBEAN_CROP = registerBlockWithoutBlockItem("soybean_crop",
            properties -> new SoybeanCropBlock(properties.noCollision().randomTicks().instabreak().sound(BlockSoundSets.CROP).pushReaction(PushReaction.POPPED)));

    public static final Block PAPER_LANTERN = registerBlock("paper_lantern",
            properties -> new PaperLanternBlock(properties.strength(0.5f)
                    .sound(BlockSoundSets.SCAFFOLDING).noOcclusion().lightLevel(state -> state.getValue(PaperLanternBlock.CLICKED) ? 15 : 0)));

    public static final Block STONE_LANTERN = registerBlock("stone_lantern",
            properties -> new StoneLanternBlock(properties.strength(2.0f).requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.STONE).noOcclusion().lightLevel(state -> state.getValue(StoneLanternBlock.CLICKED) ? 15 : 0)));



    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return  Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name)))));
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name))));
        return  Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name), toRegister);
    }

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    public static void init() {
        FoxSpirits.LOGGER.info("Registering Mod Blocks for " + FoxSpirits.MOD_ID);
    }
}
