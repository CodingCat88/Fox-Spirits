package germants.dev.fox_spirits.mixin;

import germants.dev.fox_spirits.init.ModItems;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CraftingRecipe.class)
public interface CraftingRecipeMixin {
    @Inject(method = "getRemainingItems", at = @At("RETURN"))
    private void noBuckot(CraftingInput input, CallbackInfoReturnable<NonNullList<ItemStack>> ci) {
        if(((CraftingRecipe) this).assemble(input).is(ModItems.SOY_MILK)) {
            ci.getReturnValue().replaceAll(itemStack -> itemStack.is(Items.BUCKET) ? ItemStack.EMPTY : itemStack);
        }
    }
}
