package net.minecraft.village;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.math.MathHelper;
import java.util.Optional;

public class TradeOffer {
	public static int DEFAULT_MAX_USES;
	public static int MAX_EMERALD_PRICE;
	public static Codec<TradeOffer> CODEC;
	public static PacketCodec<RegistryByteBuf, TradeOffer> PACKET_CODEC;
	private TradedItem firstBuyItem;
	private Optional<TradedItem> secondBuyItem;
	private ItemStack sellItem;
	private int uses;
	private int maxUses;
	private boolean rewardingPlayerExperience;
	private int specialPrice;
	private int demandBonus;
	private float priceMultiplier;
	private int merchantExperience;
	public TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int uses, int maxUses, boolean rewardingPlayerExperience, int specialPrice, int demandBonus, float priceMultiplier, int merchantExperience) { throw new UnsupportedOperationException(); }
	public TradeOffer(TradedItem buyItem, ItemStack sellItem, int maxUses, int merchantExperience, float priceMultiplier) { throw new UnsupportedOperationException(); }
	public TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int maxUses, int merchantExperience, float priceMultiplier) { throw new UnsupportedOperationException(); }
	public TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int uses, int maxUses, int merchantExperience, float priceMultiplier) { throw new UnsupportedOperationException(); }
	public TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int uses, int maxUses, int merchantExperience, float priceMultiplier, int demandBonus) { throw new UnsupportedOperationException(); }
	public TradeOffer(TradeOffer offer) { throw new UnsupportedOperationException(); }
	public ItemStack getOriginalFirstBuyItem() { throw new UnsupportedOperationException(); }
	public ItemStack getDisplayedFirstBuyItem() { throw new UnsupportedOperationException(); }
	public ItemStack getDisplayedSecondBuyItem() { throw new UnsupportedOperationException(); }
	public TradedItem getFirstBuyItem() { throw new UnsupportedOperationException(); }
	public Optional<TradedItem> getSecondBuyItem() { throw new UnsupportedOperationException(); }
	public ItemStack getSellItem() { throw new UnsupportedOperationException(); }
	public ItemStack copySellItem() { throw new UnsupportedOperationException(); }
	public int getUses() { throw new UnsupportedOperationException(); }
	public int getMaxUses() { throw new UnsupportedOperationException(); }
	public int getDemandBonus() { throw new UnsupportedOperationException(); }
	public int getSpecialPrice() { throw new UnsupportedOperationException(); }
	public float getPriceMultiplier() { throw new UnsupportedOperationException(); }
	public int getMerchantExperience() { throw new UnsupportedOperationException(); }
	public boolean isDisabled() { throw new UnsupportedOperationException(); }
	public boolean hasBeenUsed() { throw new UnsupportedOperationException(); }
	public boolean shouldRewardPlayerExperience() { throw new UnsupportedOperationException(); }
	public void use() { throw new UnsupportedOperationException(); }
	public void resetUses() { throw new UnsupportedOperationException(); }
	public void disable() { throw new UnsupportedOperationException(); }
	public void setSpecialPrice(int specialPrice) { throw new UnsupportedOperationException(); }
	public void increaseSpecialPrice(int increment) { throw new UnsupportedOperationException(); }
	public void clearSpecialPrice() { throw new UnsupportedOperationException(); }
	public void updateDemandBonus() { throw new UnsupportedOperationException(); }
	public boolean matchesBuyItems(ItemStack firstStack, ItemStack secondStack) { throw new UnsupportedOperationException(); }
	public boolean depleteBuyItems(ItemStack firstBuyStack, ItemStack secondBuyStack) { throw new UnsupportedOperationException(); }
	public TradeOffer copy() { throw new UnsupportedOperationException(); }
	private int calculateFirstBuyCount(TradedItem item) { throw new UnsupportedOperationException(); }
	private static void write(RegistryByteBuf buf, TradeOffer offer) { throw new UnsupportedOperationException(); }
	public static TradeOffer read(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public TradeOffer() {}
}
