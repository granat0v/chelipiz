package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.EventType;
import jdk.jfr.Label;
import jdk.jfr.Name;
import net.minecraft.obfuscate.DontObfuscate;
import java.net.SocketAddress;

public class PacketReceivedEvent extends PacketEvent {
	public static String NAME;
	public static EventType TYPE;
	public PacketReceivedEvent(String string, String string2, String string3, SocketAddress socketAddress, int i) { throw new UnsupportedOperationException(); }
	public PacketReceivedEvent() {}
}
