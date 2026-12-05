package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import java.net.SocketAddress;

public abstract class PacketEvent extends Event {
	public String protocolId;
	public String packetDirection;
	public String packetId;
	public String remoteAddress;
	public int bytes;
	public PacketEvent(String protocolId, String packetDirection, String packetId, SocketAddress remoteAddress, int bytes) { throw new UnsupportedOperationException(); }
	public static final class Names {
		public static String REMOTE_ADDRESS;
		public static String PROTOCOL_ID;
		public static String PACKET_DIRECTION;
		public static String PACKET_ID;
		public static String BYTES;
		public Names() { throw new UnsupportedOperationException(); }
	}
	public PacketEvent() {}
}
