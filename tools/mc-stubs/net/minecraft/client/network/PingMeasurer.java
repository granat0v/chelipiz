package net.minecraft.client.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;

public class PingMeasurer {
	private ClientPlayNetworkHandler handler;
	private MultiValueDebugSampleLogImpl log;
	public PingMeasurer(ClientPlayNetworkHandler handler, MultiValueDebugSampleLogImpl log) { throw new UnsupportedOperationException(); }
	public void ping() { throw new UnsupportedOperationException(); }
	public void onPingResult(PingResultS2CPacket packet) { throw new UnsupportedOperationException(); }
	public PingMeasurer() {}
}
