package net.minecraft.village;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.jspecify.annotations.Nullable;

public class SimpleMerchant implements Merchant {
	private PlayerEntity player;
	private TradeOfferList offers;
	private int experience;
	public SimpleMerchant(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public PlayerEntity getCustomer() { throw new UnsupportedOperationException(); }
	public void setCustomer(PlayerEntity customer) { throw new UnsupportedOperationException(); }
	public TradeOfferList getOffers() { throw new UnsupportedOperationException(); }
	public void setOffersFromServer(TradeOfferList offers) { throw new UnsupportedOperationException(); }
	public void trade(TradeOffer offer) { throw new UnsupportedOperationException(); }
	public void onSellingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isClient() { throw new UnsupportedOperationException(); }
	public boolean canInteract(PlayerEntity other) { throw new UnsupportedOperationException(); }
	public int getExperience() { throw new UnsupportedOperationException(); }
	public void setExperienceFromServer(int experience) { throw new UnsupportedOperationException(); }
	public boolean isLeveledMerchant() { throw new UnsupportedOperationException(); }
	public SoundEvent getYesSound() { throw new UnsupportedOperationException(); }
	public SimpleMerchant() {}
}
