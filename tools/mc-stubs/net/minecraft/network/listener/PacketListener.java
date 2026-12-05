package net.minecraft.network.listener;

import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.packet.Packet;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;

public interface PacketListener {
	NetworkSide getSide();
	NetworkPhase getPhase();
	void onDisconnected(DisconnectionInfo info);
	default void onPacketException(Packet packet, Exception exception) throws CrashException { throw new UnsupportedOperationException(); }
	default DisconnectionInfo createDisconnectionInfo(Text reason, Throwable exception) { throw new UnsupportedOperationException(); }
	boolean isConnectionOpen();
	default boolean accepts(Packet<?> packet) { throw new UnsupportedOperationException(); }
	default void fillCrashReport(CrashReport report) { throw new UnsupportedOperationException(); }
	default void addCustomCrashReportInfo(CrashReport report, CrashReportSection section) { throw new UnsupportedOperationException(); }
}
