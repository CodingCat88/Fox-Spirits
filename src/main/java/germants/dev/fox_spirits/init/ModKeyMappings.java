package germants.dev.fox_spirits.init;

import com.mojang.blaze3d.platform.InputConstants;
import germants.dev.fox_spirits.FoxSpirits;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class ModKeyMappings {

    static KeyMapping.Category cat = new KeyMapping.Category(Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, "kitsune"));

    public static final KeyMapping FOXY_SLEEP = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.fox_spirits.foxy_sleep",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_I, cat));

    public static final KeyMapping FOXY_SIT = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.fox_spirits.foxy_sit",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_U, cat));

    public static void init() {
        FoxSpirits.LOGGER.info("Registering Mod Key Mappings for " + FoxSpirits.MOD_ID);
    }
}
