package germants.dev.fox_spirits.mixin;

import germants.dev.fox_spirits.init.ModItems;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin extends Avatar {
    protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    boolean no = false;

    @Override
    public @NonNull EntityDimensions getDefaultDimensions(@NonNull Pose pose) {
        if(this.getMainHandItem().is(ModItems.KITSUNE_JEWEL)) {
            return new EntityDimensions(0.6F, 0.7F, 0.4F,
                    super.getDefaultDimensions(pose).attachments(),
                    super.getDefaultDimensions(pose).fixed());
        }
        return super.getDefaultDimensions(pose);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void tick(CallbackInfo ci) {
        boolean holdup = this.getMainHandItem().is(ModItems.KITSUNE_JEWEL);
        if(holdup != no) {
            no = holdup;
            this.refreshDimensions();
        }
    }
}
