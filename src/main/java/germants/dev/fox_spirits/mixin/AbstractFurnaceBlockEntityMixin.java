package germants.dev.fox_spirits.mixin;

import germants.dev.fox_spirits.init.ModItems;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public class AbstractFurnaceBlockEntityMixin {
    @Inject(method = "burn", at = @At("HEAD"))
    private static void buckot(final NonNullList<ItemStack> items, final ItemStack inputItemStack, final ItemStack result, CallbackInfo ci) {
        if(inputItemStack.is(ModItems.SOY_MILK)) {
            items.set(0, new ItemStack(Items.BUCKET));
        }
    }
}
