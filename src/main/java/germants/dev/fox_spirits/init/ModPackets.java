package germants.dev.fox_spirits.init;

import germants.dev.fox_spirits.init.networking.ServerboundPackets;
import germants.dev.fox_spirits.init.networking.packet.FoxyKeybindPayloadC2S;
import germants.dev.fox_spirits.init.networking.packet.FoxyScreenPayloadC2S;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;

public class ModPackets {

    private static void registerClientboundPackets(PayloadTypeRegistry<RegistryFriendlyByteBuf> registry) {

    }

    private static void registerServerboundPackets(PayloadTypeRegistry<RegistryFriendlyByteBuf> registry) {
        registry.register(FoxyScreenPayloadC2S.TYPE, FoxyScreenPayloadC2S.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(FoxyScreenPayloadC2S.TYPE, ServerboundPackets::handleFoxyScreenPayload);
        registry.register(FoxyKeybindPayloadC2S.TYPE, FoxyKeybindPayloadC2S.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(FoxyKeybindPayloadC2S.TYPE, ServerboundPackets::handleFoxyKeybindPayload);
    }

    public static void init() {
        registerClientboundPackets(PayloadTypeRegistry.clientboundPlay());
        registerServerboundPackets(PayloadTypeRegistry.serverboundPlay());
    }

}
