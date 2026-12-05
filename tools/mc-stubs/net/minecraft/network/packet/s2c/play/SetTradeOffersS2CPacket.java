package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.village.TradeOfferList;

public class SetTradeOffersS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, SetTradeOffersS2CPacket> CODEC;
	private int syncId;
	private TradeOfferList offers;
	private int levelProgress;
	private int experience;
	private boolean leveled;
	private boolean refreshable;
	public SetTradeOffersS2CPacket(int syncId, TradeOfferList offers, int levelProgress, int experience, boolean leveled, boolean refreshable) { throw new UnsupportedOperationException(); }
	public SetTradeOffersS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<SetTradeOffersS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getSyncId() { throw new UnsupportedOperationException(); }
	public TradeOfferList getOffers() { throw new UnsupportedOperationException(); }
	public int getLevelProgress() { throw new UnsupportedOperationException(); }
	public int getExperience() { throw new UnsupportedOperationException(); }
	public boolean isLeveled() { throw new UnsupportedOperationException(); }
	public boolean isRefreshable() { throw new UnsupportedOperationException(); }
	public SetTradeOffersS2CPacket() {}
}
