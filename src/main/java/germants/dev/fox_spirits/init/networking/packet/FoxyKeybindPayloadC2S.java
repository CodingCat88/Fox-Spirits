package germants.dev.fox_spirits.init.networking.packet;

import germants.dev.fox_spirits.FoxSpirits;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record FoxyKeybindPayloadC2S(String name) implements CustomPacketPayload{
    public static final Type<FoxyKeybindPayloadC2S> TYPE = new Type<>(
            Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, "foxy_keybind_payload"));

    public static final StreamCodec<RegistryFriendlyByteBuf, FoxyKeybindPayloadC2S> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            FoxyKeybindPayloadC2S::name,

            FoxyKeybindPayloadC2S::new);



    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
