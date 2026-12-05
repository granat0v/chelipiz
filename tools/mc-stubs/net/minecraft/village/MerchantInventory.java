package net.minecraft.village;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import org.jspecify.annotations.Nullable;

public class MerchantInventory implements Inventory {
	private static int SLOT_FIRST_BUY;
	private static int SLOT_SECOND_BUY;
	private static int SLOT_SELL;
	private static int INVENTORY_SIZE;
	private Merchant merchant;
	private DefaultedList<ItemStack> inventory;
	private TradeOffer tradeOffer;
	private int offerIndex;
	private int merchantRewardedExperience;
	public MerchantInventory(Merchant merchant) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot, int amount) { throw new UnsupportedOperationException(); }
	public ItemStack removeStack(int slot) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void updateOffers() { throw new UnsupportedOperationException(); }
	public TradeOffer getTradeOffer() { throw new UnsupportedOperationException(); }
	public void setOfferIndex(int index) { throw new UnsupportedOperationException(); }
	public int getMerchantRewardedExperience() { throw new UnsupportedOperationException(); }
	private boolean isInputSlot(int slot) { throw new UnsupportedOperationException(); }
	public MerchantInventory() {}
}
