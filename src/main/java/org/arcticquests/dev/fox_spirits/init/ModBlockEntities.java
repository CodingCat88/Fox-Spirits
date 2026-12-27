package org.arcticquests.dev.fox_spirits.init;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.arcticquests.dev.fox_spirits.FoxSpirits;
import org.arcticquests.dev.fox_spirits.init.block.entity.KitsuneStatueEntity;

public class ModBlockEntities {
    public static final BlockEntityType<KitsuneStatueEntity> KITSUNE_STATUE_ENTTIY =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, "kitsune_statue_entity"),
                    FabricBlockEntityTypeBuilder.create(KitsuneStatueEntity::new, ModBlocks.KITSUNE_STATUE).build());


    public static void init() {
        FoxSpirits.LOGGER.info("Registering ModBlockEntities for " + FoxSpirits.MOD_ID);
    }
}
