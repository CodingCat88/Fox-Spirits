package germants.dev.fox_spirits.init;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import germants.dev.fox_spirits.FoxSpirits;

public class ModCreativeTabs {

    public static final CreativeModeTab FOX_SPIRITS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, "fox_spirits_items"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.KITSUNE_JEWEL))
                    .title(Component.translatable("creativeTab.fox_spirits.items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.KITSUNE_JEWEL);
                        output.accept(ModBlocks.KITSUNE_STATUE);
                        output.accept(ModItems.SOYBEAN);
                        output.accept(ModItems.SOY_MILK);
                        output.accept(ModItems.TOFU);
                        output.accept(ModItems.FRIED_TOFU);
                        output.accept(ModBlocks.PAPER_LANTERN);
                        output.accept(ModBlocks.STONE_LANTERN);
                    })
                    .build()
    );

    public static void init() {
        FoxSpirits.LOGGER.info("Registering Mod Creative Tabs " + FoxSpirits.MOD_ID);
    }
}
