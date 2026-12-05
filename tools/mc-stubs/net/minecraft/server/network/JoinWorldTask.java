package net.minecraft.server.network;

import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.config.ReadyS2CPacket;
import java.util.function.Consumer;

public class JoinWorldTask implements ServerPlayerConfigurationTask {
	public static ServerPlayerConfigurationTask.Key KEY;
	public void sendPacket(Consumer<Packet<?>> sender) { throw new UnsupportedOperationException(); }
	public ServerPlayerConfigurationTask.Key getKey() { throw new UnsupportedOperationException(); }
}
