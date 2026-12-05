package net.minecraft.network.packet;

import net.minecraft.network.NetworkSide;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.listener.ServerConfigurationPacketListener;
import net.minecraft.network.packet.c2s.config.AcceptCodeOfConductC2SPacket;
import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;
import net.minecraft.network.packet.s2c.config.*;
import net.minecraft.util.Identifier;

public class ConfigPackets {
	public static PacketType<CodeOfConductS2CPacket> CODE_OF_CONDUCT;
	public static PacketType<ReadyS2CPacket> FINISH_CONFIGURATION_S2C;
	public static PacketType<DynamicRegistriesS2CPacket> REGISTRY_DATA;
	public static PacketType<ResetChatS2CPacket> RESET_CHAT;
	public static PacketType<SelectKnownPacksS2CPacket> SELECT_KNOWN_PACKS_S2C;
	public static PacketType<FeaturesS2CPacket> UPDATE_ENABLED_FEATURES;
	public static PacketType<AcceptCodeOfConductC2SPacket> ACCEPT_CODE_OF_CONDUCT;
	public static PacketType<ReadyC2SPacket> FINISH_CONFIGURATION_C2S;
	public static PacketType<SelectKnownPacksC2SPacket> SELECT_KNOWN_PACKS_C2S;
	private static <T extends Packet<ClientConfigurationPacketListener>>PacketType<T> s2c(String id) { throw new UnsupportedOperationException(); }
	private static <T extends Packet<ServerConfigurationPacketListener>>PacketType<T> c2s(String id) { throw new UnsupportedOperationException(); }
}
