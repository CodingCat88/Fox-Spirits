package germants.dev.fox_spirits.init;

import germants.dev.fox_spirits.init.item.KitsuneJewelItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import germants.dev.fox_spirits.FoxSpirits;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Function;

public class ModItems {
    //Please put custom item classes into org.arcticquests.dev.fox_spirits.init.item

    //TODO Add custom item class and handle the whole kitsune transformation there
    public static final Item KITSUNE_JEWEL = registerItem("kitsune_jewel", properties -> new KitsuneJewelItem(
            properties.rarity(Rarity.EPIC).stacksTo(1).fireResistant()
    ));

    public static final Item SOYBEAN = registerItem("soybean", properties -> new BlockItem(
            ModBlocks.SOYBEAN_CROP, properties.useItemDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
    ));

    public static final Item TOFU = registerItem("tofu", properties -> new Item(
            properties.food(ModFoods.TOFU, ModFoods.TOFU_CONSUMABLE)
    ));

    public static final Item FRIED_TOFU = registerItem("fried_tofu", properties -> new Item(
            properties.food(ModFoods.FRIED_TOFU, ModFoods.FRIED_TOFU_CONSUMABLE)
    ));

    public static final Item SOY_MILK = registerItem("soy_milk", properties -> new Item(
            properties.food(ModFoods.SOY_MILK, ModFoods.SOY_MILK_CONSUMABLE).craftRemainder(Items.BUCKET).usingConvertsTo(Items.BUCKET).stacksTo(1)
    ));


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, name)))));
    }

    public static void init() {
        FoxSpirits.LOGGER.info("Registering Mod Items for " + FoxSpirits.MOD_ID);
    }
}
