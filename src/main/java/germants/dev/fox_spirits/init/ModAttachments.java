package germants.dev.fox_spirits.init;

import com.mojang.serialization.Codec;
import germants.dev.fox_spirits.FoxSpirits;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;

public class ModAttachments {

    //TODO isSitting && isSleeping

    public static final AttachmentType<String> FOXY_TRANSFORMATION = AttachmentRegistry.create(
            FoxSpirits.id("foxy_transformation"),
            builder -> builder
                    .initializer(() -> "normal")
                    .syncWith(
                            ByteBufCodecs.STRING_UTF8,
                            AttachmentSyncPredicate.all()
                    )
                    .persistent(Codec.STRING)
                    .copyOnDeath()
    );

    public static final AttachmentType<String> FOXY_POSE = AttachmentRegistry.create(
            FoxSpirits.id("foxy_pose"),
            builder -> builder
                    .initializer(() -> "normal")
                    .syncWith(
                            ByteBufCodecs.STRING_UTF8,
                            AttachmentSyncPredicate.all()
                    )
                    .persistent(Codec.STRING)
                    .copyOnDeath()
    );

    public static void init() {
        FoxSpirits.LOGGER.info("Registering Mod Attachments for " + FoxSpirits.MOD_ID);

    }
}
