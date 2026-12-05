package net.minecraft.screen.slot;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.stat.Stats;
import net.minecraft.village.Merchant;
import net.minecraft.village.MerchantInventory;
import net.minecraft.village.TradeOffer;

public class TradeOutputSlot extends Slot {
	private MerchantInventory merchantInventory;
	private PlayerEntity player;
	private Merchant merchant;
	private int amount;
	public TradeOutputSlot(PlayerEntity player, Merchant merchant, MerchantInventory merchantInventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack takeStack(int amount) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack, int amount) { throw new UnsupportedOperationException(); }
	protected void onCrafted(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onTakeItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public TradeOutputSlot() {}
}
