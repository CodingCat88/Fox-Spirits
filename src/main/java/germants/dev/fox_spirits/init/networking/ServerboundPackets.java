package germants.dev.fox_spirits.init.networking;

import germants.dev.fox_spirits.init.ModAttachments;
import germants.dev.fox_spirits.init.ModKeyMappings;
import germants.dev.fox_spirits.init.networking.packet.FoxyKeybindPayloadC2S;
import germants.dev.fox_spirits.init.networking.packet.FoxyScreenPayloadC2S;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class ServerboundPackets {
    public static void handleFoxyScreenPayload(FoxyScreenPayloadC2S foxyScreenPayloadC2S, ServerPlayNetworking.Context context) {
        if("normal".equals(foxyScreenPayloadC2S.name())) context.player().setAttached(ModAttachments.FOXY_TRANSFORMATION, "normal");
        if("var1".equals(foxyScreenPayloadC2S.name())) context.player().setAttached(ModAttachments.FOXY_TRANSFORMATION, "var1");
    }

    public static void handleFoxyKeybindPayload(FoxyKeybindPayloadC2S foxyKeybindPayloadC2S, ServerPlayNetworking.Context context) {
        if("sleepy".equals(foxyKeybindPayloadC2S.name())) context.player().setAttached(ModAttachments.FOXY_POSE, "sleepy");
        if("sitty".equals(foxyKeybindPayloadC2S.name())) context.player().setAttached(ModAttachments.FOXY_POSE, "sitty");
        if("normal".equals(foxyKeybindPayloadC2S.name())) context.player().setAttached(ModAttachments.FOXY_POSE, "normal");
    }
}