package org.arcticquests.dev.fox_spirits.util;

import net.minecraft.resources.Identifier;
import org.arcticquests.dev.fox_spirits.FoxSpirits;

public class CommonUtils {


    public static Identifier recLoc(String path) {
        return Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, path);
    }

}
