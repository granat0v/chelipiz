package net.minecraft.village;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.OptionalInt;

public interface Merchant {
	void setCustomer(PlayerEntity customer);
	PlayerEntity getCustomer();
	TradeOfferList getOffers();
	void setOffersFromServer(TradeOfferList offers);
	void trade(TradeOffer offer);
	void onSellingItem(ItemStack stack);
	int getExperience();
	void setExperienceFromServer(int experience);
	boolean isLeveledMerchant();
	SoundEvent getYesSound();
	default boolean canRefreshTrades() { throw new UnsupportedOperationException(); }
	default void sendOffers(PlayerEntity player, Text name, int levelProgress) { throw new UnsupportedOperationException(); }
	boolean isClient();
	boolean canInteract(PlayerEntity player);
}
