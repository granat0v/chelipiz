package net.minecraft.network;

import com.mojang.logging.LogUtils;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class NetworkThreadUtils {
	private static Logger LOGGER;
	public static <T extends PacketListener>void forceMainThread(Packet<T> packet, T listener, ServerWorld world) throws OffThreadException { throw new UnsupportedOperationException(); }
	public static <T extends PacketListener>void forceMainThread(Packet<T> packet, T listener, PacketApplyBatcher batcher) throws OffThreadException { throw new UnsupportedOperationException(); }
	public static <T extends PacketListener>CrashException createCrashException(Exception exception, Packet<T> packet, T listener) { throw new UnsupportedOperationException(); }
	public static <T extends PacketListener>void fillCrashReport(CrashReport report, T listener, Packet<T> packet) { throw new UnsupportedOperationException(); }
}
