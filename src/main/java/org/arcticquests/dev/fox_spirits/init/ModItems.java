package org.arcticquests.dev.fox_spirits.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import org.arcticquests.dev.fox_spirits.FoxSpirits;

import java.util.function.Function;

public class ModItems {
    //Please put custom item classes into org.arcticquests.dev.fox_spirits.init.item

    //TODO Add custom item class and handle the whole kitsune transformation there
    public static final Item KITSUNE_JEWEL = registerItem("kitsune_jewel", properties -> new Item(
            properties.rarity(Rarity.EPIC).stacksTo(1).fireResistant()
    ));

    public static final Item SOYBEAN = registerItem("soybean", properties -> new BlockItem(
            ModBlocks.SOYBEAN_CROP, properties.useItemDescriptionPrefix()
    ));


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name)))));
    }

    public static void init() {}
}
