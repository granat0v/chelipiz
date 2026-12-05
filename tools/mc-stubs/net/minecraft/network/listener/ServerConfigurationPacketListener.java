package net.minecraft.network.listener;

import net.minecraft.network.NetworkPhase;
import net.minecraft.network.packet.c2s.config.AcceptCodeOfConductC2SPacket;
import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;

public interface ServerConfigurationPacketListener extends ServerCommonPacketListener {
	default NetworkPhase getPhase() { throw new UnsupportedOperationException(); }
	void onReady(ReadyC2SPacket packet);
	void onSelectKnownPacks(SelectKnownPacksC2SPacket packet);
	void onAcceptCodeOfConduct(AcceptCodeOfConductC2SPacket packet);
}
