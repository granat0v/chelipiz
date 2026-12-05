package net.minecraft.server.network;

import net.minecraft.network.packet.Packet;
import java.util.function.Consumer;

public interface ServerPlayerConfigurationTask {
	void sendPacket(Consumer<Packet<?>> sender);
	default boolean hasFinished() { throw new UnsupportedOperationException(); }
	ServerPlayerConfigurationTask.Key getKey();
	public record Key(String id) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
}
