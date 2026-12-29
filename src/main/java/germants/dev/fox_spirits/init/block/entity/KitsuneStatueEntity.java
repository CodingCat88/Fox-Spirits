package germants.dev.fox_spirits.init.block.entity;

import germants.dev.fox_spirits.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import germants.dev.fox_spirits.init.ModBlockEntities;
import germants.dev.fox_spirits.init.ModItems;
import org.jspecify.annotations.Nullable;

public class KitsuneStatueEntity extends BlockEntity implements Merchant {
    public KitsuneStatueEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.KITSUNE_STATUE_ENTTIY, worldPosition, blockState);
    }
    private @Nullable Player tradingPlayer;
    protected @Nullable MerchantOffers offers;
    private int xp;
    private int merchantLevel = 1;
    public static final int[] NEXT_LEVEL_XP_THRESHOLDS = new int[]{0, 10, 30};
    AABB aabb = new AABB(this.getBlockPos().getX() - 3, this.getBlockPos().getY() - 3, this.getBlockPos().getZ() - 3,
            this.getBlockPos().getX() + 3, this.getBlockPos().getY() + 3, this.getBlockPos().getZ() + 3);


    @Override
    public void setTradingPlayer(@Nullable Player player) {
        this.tradingPlayer = player;
    }

    @Override
    public @Nullable Player getTradingPlayer() {
        return this.tradingPlayer;
    }

    @Override
    public MerchantOffers getOffers() {
        if (this.level instanceof ServerLevel serverLevel) {
            if (this.offers == null) {
                this.offers = new MerchantOffers();
                this.offers.add(new MerchantOffer(new ItemCost(Items.EMERALD, 4),
                        new ItemStack(ModItems.SOYBEAN),
                        Integer.MAX_VALUE,
                        1,
                        0));
                this.offers.add(new MerchantOffer(new ItemCost(ModItems.FRIED_TOFU, 3),
                        new ItemStack(Items.EMERALD, 2),
                        Integer.MAX_VALUE,
                        2,
                        0));
            }


            return this.offers;
        } else {
            throw new IllegalStateException("Cannot load Villager offers on the client");
        }
    }

    @Override
    public void overrideOffers(MerchantOffers offers) {

    }

    @Override
    public void notifyTrade(MerchantOffer offer) {
        offer.increaseUses();
        this.xp += offer.getXp();

        if(this.merchantLevel < 3 && this.xp >= NEXT_LEVEL_XP_THRESHOLDS[this.merchantLevel]) {
            this.merchantLevel++;
            switch (merchantLevel) {
                case 2 -> {
                    this.offers.add(new MerchantOffer(new ItemCost(ModItems.FRIED_TOFU, 5),
                            new ItemStack(ModBlocks.PAPER_LANTERN),
                            Integer.MAX_VALUE,
                            2,
                            0));
                    this.offers.add(new MerchantOffer(new ItemCost(ModItems.FRIED_TOFU, 6),
                            new ItemStack(ModBlocks.STONE_LANTERN),
                            Integer.MAX_VALUE,
                            3,
                            0));
                }
                case 3 ->
                    this.offers.add(new MerchantOffer(new ItemCost(ModItems.FRIED_TOFU, 32),
                            new ItemStack(ModItems.KITSUNE_JEWEL),
                            Integer.MAX_VALUE,
                            0,
                            0));
            }
            if(this.tradingPlayer instanceof ServerPlayer serverPlayer) {
                serverPlayer.sendMerchantOffers(serverPlayer.containerMenu.containerId,
                        this.getOffers(),
                        this.merchantLevel,
                        this.getVillagerXp(),
                        this.showProgressBar(),
                        this.canRestock());
            }
        }
        this.setChanged();
    }

    @Override
    public void notifyTradeUpdated(ItemStack itemStack) {

    }

    @Override
    public int getVillagerXp() {
        return this.xp;
    }

    @Override
    public void overrideXp(int xp) {

    }

    @Override
    public boolean showProgressBar() {
        return true;
    }

    @Override
    public SoundEvent getNotifyTradeSound() {
        return null;
    }

    @Override
    public boolean isClientSide() {
        if(level != null)  return this.level.isClientSide();
        else return false;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.getTradingPlayer() == player && player.isAlive() && player.isWithinEntityInteractionRange(aabb, 1.0);
    }

    public int getMerchantLevel() {
        return this.merchantLevel;
    }

    public static int getMinXpPerLevel(final int level) {
        return canLevelUp(level) ? NEXT_LEVEL_XP_THRESHOLDS[level - 1] : 0;
    }

    public static int getMaxXpPerLevel(final int level) {
        return canLevelUp(level) ? NEXT_LEVEL_XP_THRESHOLDS[level] : 0;
    }

    public static boolean canLevelUp(final int currentLevel) {
        return currentLevel >= 1 && currentLevel < 3;
    }


    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("xp", this.xp);
        output.putInt("merchantLevel", this.merchantLevel);
        if (!this.level.isClientSide() && this.offers != null) {
            output.store("Offers", MerchantOffers.CODEC, this.offers);
        }
        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        this.xp = input.getIntOr("xp", 0);
        this.merchantLevel = input.getIntOr("merchantLevel", 1);
        this.offers = input.read("Offers", MerchantOffers.CODEC).orElse(null);
        super.loadAdditional(input);
    }
}
