package germants.dev.fox_spirits.init;

import germants.dev.fox_spirits.FoxSpirits;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties TOFU = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).build();
    public static final FoodProperties FRIED_TOFU = new FoodProperties.Builder().nutrition(6).saturationModifier(0.5f).build();
    public static final FoodProperties SOY_MILK = new FoodProperties.Builder().nutrition(2).saturationModifier(0.25f).alwaysEdible().build();

    public static final Consumable TOFU_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f).sound(SoundEvents.GENERIC_EAT).build();

    public static final Consumable FRIED_TOFU_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f).sound(SoundEvents.GENERIC_EAT).build();

    public static final Consumable SOY_MILK_CONSUMABLE = Consumables.defaultDrink()
            .onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE).build();

    public static void init() {
        FoxSpirits.LOGGER.info("Registering Mod Foods for " + FoxSpirits.MOD_ID);
    }
}
