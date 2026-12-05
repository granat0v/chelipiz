package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import net.minecraft.obfuscate.DontObfuscate;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class NetworkSummaryEvent extends Event {
	public static String EVENT_NAME;
	public static EventType TYPE;
	public String remoteAddress;
	public long sentBytes;
	public int sentPackets;
	public long receivedBytes;
	public int receivedPackets;
	public NetworkSummaryEvent(String remoteAddress) { throw new UnsupportedOperationException(); }
	public static final class Names {
		public static String REMOTE_ADDRESS;
		public static String SENT_BYTES;
		public static String SENT_PACKETS;
		public static String RECEIVED_BYTES;
		public static String RECEIVED_PACKETS;
		public Names() { throw new UnsupportedOperationException(); }
	}
	public static final class Recorder {
		private AtomicLong sentBytes;
		private AtomicInteger sentPackets;
		private AtomicLong receivedBytes;
		private AtomicInteger receivedPackets;
		private NetworkSummaryEvent event;
		public Recorder(String remoteAddress) { throw new UnsupportedOperationException(); }
		public void addSentPacket(int bytes) { throw new UnsupportedOperationException(); }
		public void addReceivedPacket(int bytes) { throw new UnsupportedOperationException(); }
		public void commit() { throw new UnsupportedOperationException(); }
		public Recorder() {}
	}
	public NetworkSummaryEvent() {}
}
