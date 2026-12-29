package germants.dev.fox_spirits.init.item;

import germants.dev.fox_spirits.init.screen.FoxyScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class KitsuneJewelItem extends Item {
    public KitsuneJewelItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if(player.isShiftKeyDown() && level.isClientSide()) Minecraft.getInstance().gui.setScreen(new FoxyScreen(Component.literal("Customize your Foxy!")));
        return InteractionResult.SUCCESS;
    }
}
