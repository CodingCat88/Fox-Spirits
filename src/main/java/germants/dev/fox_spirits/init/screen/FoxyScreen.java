package germants.dev.fox_spirits.init.screen;

import germants.dev.fox_spirits.FoxSpirits;
import germants.dev.fox_spirits.init.ModAttachments;
import germants.dev.fox_spirits.init.networking.packet.FoxyScreenPayloadC2S;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class FoxyScreen extends Screen {
    public FoxyScreen(Component title) {
        super(title);
    }

    private static final Identifier FOXY_GUI = Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, "textures/gui/foxy.png");

    private static final int foxy_width = 176;
    private static final int foxy_height = 88;

    @Override
    protected void init() {
        super.init();

        int xo = (this.width - foxy_width) / 2;
        int yo = (this.height - foxy_height) / 2;

        int buttonX = xo + 90;

        Button normalFoxy = Button.builder(Component.literal("Normal"), (btn) -> {
            if(this.minecraft.player != null) {
                ClientPlayNetworking.send(new FoxyScreenPayloadC2S("normal"));
            }
        }).bounds(buttonX, yo + 24, 76, 20).build();
        this.addRenderableWidget(normalFoxy);
        Button snowyFoxy = Button.builder(Component.literal("Variant 1"), (btn) -> {
            if(this.minecraft.player != null) {
                ClientPlayNetworking.send(new FoxyScreenPayloadC2S("var1"));
            }
        }).bounds(buttonX, yo + 50, 76, 20).build();
        this.addRenderableWidget(snowyFoxy);

    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);

        int xo = (this.width - foxy_width) / 2;
        int yo = (this.height - foxy_height) / 2;

        graphics.blit(
                GuiPipeline.TEXTURED,
                FOXY_GUI,
                xo, yo,
                0.0F, 0.0F,
                foxy_width, foxy_height,
                foxy_width, foxy_height
        );

        graphics.text(this.font, this.title, xo + (foxy_width - this.font.width(this.title)) / 2, yo + 6, 0xFF404040, false);

        if (this.minecraft.player != null) {
            EntityPortraitWidget.extractEntityInInventoryFollowsMouse(
                    graphics,
                    xo + 8, yo + 8,
                    xo + 80, yo + 80,
                    30.0F, 0.0625F,
                    this.minecraft.player
            );
        }
    }

    @Override
    public boolean isInGameUi() {
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
