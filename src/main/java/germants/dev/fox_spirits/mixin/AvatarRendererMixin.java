package germants.dev.fox_spirits.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import germants.dev.fox_spirits.FoxSpirits;
import germants.dev.fox_spirits.init.ModItems;
import germants.dev.fox_spirits.init.ModKeyMappings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.model.animal.fox.AdultFoxModel;
import net.minecraft.client.model.animal.fox.FoxModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.FoxRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import static germants.dev.fox_spirits.init.ModAttachments.FOXY_POSE;
import static germants.dev.fox_spirits.init.ModAttachments.FOXY_TRANSFORMATION;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin<AvatarlikeEntity extends Avatar & ClientAvatarEntity> extends LivingEntityRenderer<AvatarlikeEntity, AvatarRenderState, PlayerModel> {
    public AvatarRendererMixin(EntityRendererProvider.Context context, PlayerModel model, float shadow) {
        super(context, model, shadow);
    }

    @Unique
    private static final Identifier FOX_TEXTURE = Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, "textures/entity/kitsune.png");
    private static final Identifier FOX_SLEEPY_TEXTURE = Identifier.fromNamespaceAndPath(FoxSpirits.MOD_ID, "textures/entity/kitsune_sleep.png");
    private static final Identifier SNOW_FOX_TEXTURE = Identifier.withDefaultNamespace("textures/entity/fox/fox_snow.png");
    private static final Identifier SNOW_FOX_SLEEPY_TEXTURE = Identifier.withDefaultNamespace("textures/entity/fox/fox_snow_sleep.png");

    @Unique
    private FoxModel foxyModel;

    @Override
    public void submit(AvatarRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if(foxyModel == null) foxyModel = new AdultFoxModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.FOX));

        if(Minecraft.getInstance().level != null && Minecraft.getInstance().level.getEntity(state.id) instanceof Player player
                && player.getMainHandItem().is(ModItems.KITSUNE_JEWEL)) {

            FoxRenderState foxyRenderState = new FoxRenderState();

            foxyRenderState.ageInTicks = state.ageInTicks;
            foxyRenderState.bodyRot = state.bodyRot;
            foxyRenderState.walkAnimationPos = state.walkAnimationPos;
            foxyRenderState.walkAnimationSpeed = state.walkAnimationSpeed;
            foxyRenderState.xRot = state.xRot;
            foxyRenderState.yRot = state.yRot;
            foxyRenderState.isCrouching = state.isCrouching;
            if ("sleepy".equals(player.getAttachedOrElse(FOXY_POSE, "sleepy")) && !(player.getDeltaMovement().horizontalDistanceSqr() > 0.0001) && player.onGround() && !player.isShiftKeyDown()) {
                foxyRenderState.isSleeping = true;
            } else foxyRenderState.isSleeping = state.hasPose(Pose.SLEEPING);
            if ("sitty".equals(player.getAttachedOrElse(FOXY_POSE, "sleepy")) && !(player.getDeltaMovement().horizontalDistanceSqr() > 0.0001) && player.onGround() && !player.isShiftKeyDown()) {
                foxyRenderState.isSitting = true;
            } else foxyRenderState.isSitting = false;
            foxyRenderState.deathTime = state.deathTime;

            poseStack.pushPose();
            poseStack.rotateDegrees(Axis.YP, 180.0F - state.bodyRot);
            poseStack.scale(-1.0F, -1.0F, 1.0F);
            poseStack.translate(0.0F, -1.501F, 0.0F);

            if(!foxyRenderState.isSleeping && "normal".equals(player.getAttachedOrElse(FOXY_TRANSFORMATION, "normal"))) {
                submitNodeCollector.submitModel(foxyModel,
                        foxyRenderState,
                        poseStack,
                        RenderTypes.entityCutout(FOX_TEXTURE),
                        state.lightCoords,
                        OverlayTexture.NO_OVERLAY,
                        -1,
                        (UvMapping)null,
                        state.outlineColor);
            }
            if(foxyRenderState.isSleeping && "normal".equals(player.getAttachedOrElse(FOXY_TRANSFORMATION, "normal"))) {
                submitNodeCollector.submitModel(foxyModel,
                        foxyRenderState,
                        poseStack,
                        RenderTypes.entityCutout(FOX_SLEEPY_TEXTURE),
                        state.lightCoords,
                        OverlayTexture.NO_OVERLAY,
                        -1,
                        (UvMapping)null,
                        state.outlineColor);
            }
            if(!foxyRenderState.isSleeping && "snow".equals(player.getAttachedOrElse(FOXY_TRANSFORMATION, "normal"))) {
                submitNodeCollector.submitModel(foxyModel,
                        foxyRenderState,
                        poseStack,
                        RenderTypes.entityCutout(SNOW_FOX_TEXTURE),
                        state.lightCoords,
                        OverlayTexture.NO_OVERLAY,
                        -1,
                        (UvMapping)null,
                        state.outlineColor);
            }
            if(foxyRenderState.isSleeping && "snow".equals(player.getAttachedOrElse(FOXY_TRANSFORMATION, "normal"))) {
                submitNodeCollector.submitModel(foxyModel,
                        foxyRenderState,
                        poseStack,
                        RenderTypes.entityCutout(SNOW_FOX_SLEEPY_TEXTURE),
                        state.lightCoords,
                        OverlayTexture.NO_OVERLAY,
                        -1,
                        (UvMapping)null,
                        state.outlineColor);
            }

            poseStack.popPose();
            return;
        }

        super.submit(state, poseStack, submitNodeCollector, camera);
    }
}


