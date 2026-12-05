package net.minecraft.screen;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.TradeOutputSlot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.village.*;

public class MerchantScreenHandler extends ScreenHandler {
	protected static int INPUT_1_ID;
	protected static int INPUT_2_ID;
	protected static int OUTPUT_ID;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private static int INPUT_1_X;
	private static int INPUT_2_X;
	private static int OUTPUT_X;
	private static int SLOT_Y;
	private Merchant merchant;
	private MerchantInventory merchantInventory;
	private int levelProgress;
	private boolean leveled;
	private boolean canRefreshTrades;
	public MerchantScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public MerchantScreenHandler(int syncId, PlayerInventory playerInventory, Merchant merchant) { throw new UnsupportedOperationException(); }
	public void setLeveled(boolean leveled) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public void setRecipeIndex(int index) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public int getExperience() { throw new UnsupportedOperationException(); }
	public int getMerchantRewardedExperience() { throw new UnsupportedOperationException(); }
	public void setExperienceFromServer(int experience) { throw new UnsupportedOperationException(); }
	public int getLevelProgress() { throw new UnsupportedOperationException(); }
	public void setLevelProgress(int levelProgress) { throw new UnsupportedOperationException(); }
	public void setCanRefreshTrades(boolean canRefreshTrades) { throw new UnsupportedOperationException(); }
	public boolean canRefreshTrades() { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	private void playYesSound() { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void switchTo(int recipeIndex) { throw new UnsupportedOperationException(); }
	private void autofill(int slot, TradedItem tradedItem) { throw new UnsupportedOperationException(); }
	public void setOffers(TradeOfferList offers) { throw new UnsupportedOperationException(); }
	public TradeOfferList getRecipes() { throw new UnsupportedOperationException(); }
	public boolean isLeveled() { throw new UnsupportedOperationException(); }
	public MerchantScreenHandler() {}
}
