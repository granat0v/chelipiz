package net.minecraft.network;

import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.crash.CrashException;
import org.slf4j.Logger;
import java.util.Queue;
import java.util.concurrent.RejectedExecutionException;

public class PacketApplyBatcher implements AutoCloseable {
	static Logger LOGGER;
	private Queue<Entry<?>> entries;
	private Thread thread;
	private boolean closed;
	public PacketApplyBatcher(Thread thread) { throw new UnsupportedOperationException(); }
	public boolean isOnThread() { throw new UnsupportedOperationException(); }
	public <T extends PacketListener>void add(T listener, Packet<T> packet) { throw new UnsupportedOperationException(); }
	public void apply() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	record Entry<T>(T listener, Packet<T> packet) {
		public void apply() { throw new UnsupportedOperationException(); }
	}
	public PacketApplyBatcher() {}
}
