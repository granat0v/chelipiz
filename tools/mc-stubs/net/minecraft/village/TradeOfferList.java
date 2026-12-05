package net.minecraft.village;

import com.mojang.serialization.Codec;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class TradeOfferList extends ArrayList<TradeOffer> {
	public static Codec<TradeOfferList> CODEC;
	public static PacketCodec<RegistryByteBuf, TradeOfferList> PACKET_CODEC;
	public TradeOfferList() { throw new UnsupportedOperationException(); }
	public TradeOfferList(int size) { throw new UnsupportedOperationException(); }
	public TradeOfferList(Collection<TradeOffer> tradeOffers) { throw new UnsupportedOperationException(); }
	public TradeOffer getValidOffer(ItemStack firstBuyItem, ItemStack secondBuyItem, int index) { throw new UnsupportedOperationException(); }
	public TradeOfferList copy() { throw new UnsupportedOperationException(); }
}
