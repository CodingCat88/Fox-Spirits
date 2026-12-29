package germants.dev.fox_spirits;

import germants.dev.fox_spirits.init.ModAttachments;
import germants.dev.fox_spirits.init.ModKeyMappings;
import germants.dev.fox_spirits.init.networking.packet.FoxyKeybindPayloadC2S;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class FoxSpiritsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModKeyMappings.init();

        ClientTickEvents.END_CLIENT_TICK.register(FoxSpiritsClient::onEndTick);
    }

    private static void onEndTick(Minecraft minecraft) {
        while (ModKeyMappings.FOXY_SLEEP.consumeClick()) {
            if (minecraft.player != null &&  "sleepy".equals(minecraft.player.getAttachedOrElse(ModAttachments.FOXY_POSE, "normal"))) {
                ClientPlayNetworking.send(new FoxyKeybindPayloadC2S("normal"));
            }
            if (minecraft.player != null &&  "normal".equals(minecraft.player.getAttachedOrElse(ModAttachments.FOXY_POSE, "normal"))) {
                ClientPlayNetworking.send(new FoxyKeybindPayloadC2S("sleepy"));
            }
            if (minecraft.player != null &&  "sitty".equals(minecraft.player.getAttachedOrElse(ModAttachments.FOXY_POSE, "normal"))) {
                ClientPlayNetworking.send(new FoxyKeybindPayloadC2S("sleepy"));
            }
        }
        while (ModKeyMappings.FOXY_SIT.consumeClick()) {
            if (minecraft.player != null &&  "sitty".equals(minecraft.player.getAttachedOrElse(ModAttachments.FOXY_POSE, "normal"))) {
                ClientPlayNetworking.send(new FoxyKeybindPayloadC2S("normal"));
            }
            if (minecraft.player != null &&  "normal".equals(minecraft.player.getAttachedOrElse(ModAttachments.FOXY_POSE, "normal"))) {
                ClientPlayNetworking.send(new FoxyKeybindPayloadC2S("sitty"));
            }
            if (minecraft.player != null &&  "sleepy".equals(minecraft.player.getAttachedOrElse(ModAttachments.FOXY_POSE, "normal"))) {
                ClientPlayNetworking.send(new FoxyKeybindPayloadC2S("sitty"));
            }
        }
    }
}
