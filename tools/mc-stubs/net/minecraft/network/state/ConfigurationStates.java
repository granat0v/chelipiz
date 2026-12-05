package net.minecraft.network.state;

import net.minecraft.network.NetworkPhase;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.listener.ServerConfigurationPacketListener;
import net.minecraft.network.packet.CommonPackets;
import net.minecraft.network.packet.ConfigPackets;
import net.minecraft.network.packet.CookiePackets;
import net.minecraft.network.packet.c2s.common.*;
import net.minecraft.network.packet.c2s.config.AcceptCodeOfConductC2SPacket;
import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;
import net.minecraft.network.packet.s2c.common.*;
import net.minecraft.network.packet.s2c.config.*;

public class ConfigurationStates {
	public static NetworkStateFactory<ServerConfigurationPacketListener, PacketByteBuf> C2S_FACTORY;
	public static NetworkState<ServerConfigurationPacketListener> C2S;
	public static NetworkStateFactory<ClientConfigurationPacketListener, PacketByteBuf> S2C_FACTORY;
	public static NetworkState<ClientConfigurationPacketListener> S2C;
}
