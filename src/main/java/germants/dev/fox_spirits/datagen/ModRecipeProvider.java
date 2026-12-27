package germants.dev.fox_spirits.datagen;

import germants.dev.fox_spirits.FoxSpirits;
import germants.dev.fox_spirits.init.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.block.Blocks;
import germants.dev.fox_spirits.init.ModBlocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipe, BootstrapContext<Advancement> advancement) {
        return new RecipeProvider(recipe, advancement) {
            @Override
            public void buildRecipes() {
                stonecutterResultFromBase(RecipeCategory.DECORATIONS, ModBlocks.KITSUNE_STATUE, Blocks.STONE_BRICKS);

                oreSmelting(List.of(ModItems.SOY_MILK), RecipeCategory.FOOD, CookingBookCategory.FOOD, ModItems.TOFU, 0.25f, 200, "fox_spirits");
                oreSmelting(List.of(ModItems.TOFU), RecipeCategory.FOOD, CookingBookCategory.FOOD, ModItems.FRIED_TOFU, 0.25f, 200, "fox_spirits");

                oreCooking(SmokingRecipe::new, List.of(ModItems.SOY_MILK), RecipeCategory.FOOD, CookingBookCategory.FOOD, ModItems.TOFU, 0.25f, 100, "fox_spirits", "_from_smoking");
                oreCooking(SmokingRecipe::new, List.of(ModItems.TOFU), RecipeCategory.FOOD, CookingBookCategory.FOOD, ModItems.FRIED_TOFU, 0.25f, 100, "fox_spirits", "_from_smoking");

                shapeless(RecipeCategory.FOOD, ModItems.SOY_MILK, 1)
                        .requires(ModItems.SOYBEAN)
                        .requires(Items.WATER_BUCKET)
                        .unlockedBy(getHasName(ModItems.SOYBEAN), has(ModItems.SOYBEAN))
                        .unlockedBy(getHasName(Items.WATER_BUCKET), has(Items.WATER_BUCKET))
                        .group("fox_spirits")
                        .save(output, "soy_milk_from_soybean_and_water");
            }
        };
    }

    @Override
    public String getName() {
        return "Fox Spirits Recipes";
    }
}
