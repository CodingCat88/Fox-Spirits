package org.arcticquests.dev.fox_spirits.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MerchantMenu;
import org.arcticquests.dev.fox_spirits.init.block.entity.KitsuneStatueEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MerchantScreen.class)
public class MerchantScreenMixin extends AbstractContainerScreen<MerchantMenu> {
    public MerchantScreenMixin(MerchantMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Unique
    private static final Identifier EXPERIENCE_BAR_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("container/villager/experience_bar_background");
    @Unique
    private static final Identifier EXPERIENCE_BAR_CURRENT_SPRITE = Identifier.withDefaultNamespace("container/villager/experience_bar_current");
    @Unique
    private static final Identifier EXPERIENCE_BAR_RESULT_SPRITE = Identifier.withDefaultNamespace("container/villager/experience_bar_result");

    @Unique
    private static final Component TRADES_LABEL = Component.translatable("kitsune_merchant.trades");

    @Inject(method = "extractLabels", at = @At("HEAD"), cancellable = true)
    private void meNoVillager(final GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!this.title.getString().startsWith("Kitsune Statue")) return;
        ci.cancel();

        int traderLevel = this.menu.getTraderLevel();
        if (traderLevel > 0 && traderLevel <= 3 && this.menu.showProgressBar()) {
            Component titleAndLevel = Component.translatable("kitsune_merchant.title", this.title, Component.translatable("kitsune_merchant.level." + traderLevel));
            int totalWidth = this.font.width(titleAndLevel);
            int startX = 49 + this.imageWidth / 2 - totalWidth / 2;
            graphics.text(this.font, titleAndLevel, startX, 6, -12566464, false);
        } else {
            graphics.text(this.font, this.title, 49 + this.imageWidth / 2 - this.font.width(this.title) / 2, 6, -12566464, false);
        }

        graphics.text(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, -12566464, false);
        //int textWidth = this.font.width(TRADES_LABEL);
        //graphics.text(this.font, TRADES_LABEL, 5 - textWidth / 2 + 48, 6, -12566464, false);
    }

    @Inject(method = "extractProgressBar", at = @At("HEAD"), cancellable = true)
    private void AHHHHHHHH(final GuiGraphicsExtractor graphics, final int xo, final int yo, CallbackInfo ci) {
        if (!this.title.getString().startsWith("Kitsune Statue")) return;
        ci.cancel();

        int traderLevel = this.menu.getTraderLevel();
        int traderXp = this.menu.getTraderXp();
        if (traderLevel < 3) {
            graphics.blitSprite(GuiPipeline.TEXTURED, EXPERIENCE_BAR_BACKGROUND_SPRITE, xo + 136, yo + 16, 102, 5);
            int minXp = KitsuneStatueEntity.getMinXpPerLevel(traderLevel);
            if (traderXp >= minXp && KitsuneStatueEntity.canLevelUp(traderLevel)) {
                float multiplier = 102.0F / (KitsuneStatueEntity.getMaxXpPerLevel(traderLevel) - minXp);
                int w = Math.min(Mth.floor(multiplier * (traderXp - minXp)), 102);
                graphics.blitSprite(GuiPipeline.TEXTURED, EXPERIENCE_BAR_CURRENT_SPRITE, 102, 5, 0, 0, xo + 136, yo + 16, w, 5);
                int futureXp = this.menu.getFutureTraderXp();
                if (futureXp > 0) {
                    int futureXpWidth = Math.min(Mth.floor(futureXp * multiplier), 102 - w);
                    graphics.blitSprite(GuiPipeline.TEXTURED, EXPERIENCE_BAR_RESULT_SPRITE, 102, 5, w, 0, xo + 136 + w, yo + 16, futureXpWidth, 5);
                }
            }
        }
    }

}
