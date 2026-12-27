package org.arcticquests.dev.fox_spirits.init;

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
import org.arcticquests.dev.fox_spirits.FoxSpirits;
import org.arcticquests.dev.fox_spirits.init.block.KitsuneStatue;
import org.arcticquests.dev.fox_spirits.init.block.SoybeanCropBlock;

import java.util.function.Function;

public class ModBlocks {

    public static final Block KITSUNE_STATUE = registerBlock("kitsune_statue",
            properties -> new KitsuneStatue(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));

    public static final Block SOYBEAN_CROP = registerBlockWithoutBlockItem("soybean_crop",
            properties -> new SoybeanCropBlock(properties.noCollision().randomTicks().instabreak().sound(BlockSoundSets.CROP).pushReaction(PushReaction.POPPED)));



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
