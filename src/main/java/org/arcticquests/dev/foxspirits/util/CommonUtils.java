package org.arcticquests.dev.foxspirits.util;

import net.minecraft.resources.Identifier;

public class CommonUtils {

    private static final String MOD_ID = "foxspirits";

    public static Identifier recLoc(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

}
