package germants.dev.fox_spirits;

import germants.dev.fox_spirits.init.*;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FoxSpirits implements ModInitializer {
	public static final String MOD_ID = "fox_spirits";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello ModFest!");
        ModCreativeTabs.init();
        ModItems.init();
        ModBlocks.init();
		ModBlockEntities.init();
		ModAttachments.init();
		ModPackets.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
