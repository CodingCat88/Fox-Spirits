package germants.dev.fox_spirits.init;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;

public class ModFoods {
    public static final FoodProperties TOFU = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).build();
    public static final FoodProperties FRIED_TOFU = new FoodProperties.Builder().nutrition(6).saturationModifier(0.5f).build();
    public static final FoodProperties SOY_MILK = new FoodProperties.Builder().nutrition(0).saturationModifier(0f).build();

    public static final Consumable TOFU_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f).sound(SoundEvents.GENERIC_EAT).build();

    public static final Consumable FRIED_TOFU_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f).sound(SoundEvents.GENERIC_EAT).build();

    public static final Consumable SOY_MILK_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.6f).sound(SoundEvents.GENERIC_DRINK).build();
}
