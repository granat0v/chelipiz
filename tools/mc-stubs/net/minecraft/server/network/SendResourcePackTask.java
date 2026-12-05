package net.minecraft.server.network;

import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.server.MinecraftServer;
import java.util.Optional;
import java.util.function.Consumer;

public class SendResourcePackTask implements ServerPlayerConfigurationTask {
	public static ServerPlayerConfigurationTask.Key KEY;
	private MinecraftServer.ServerResourcePackProperties packProperties;
	public SendResourcePackTask(MinecraftServer.ServerResourcePackProperties packProperties) { throw new UnsupportedOperationException(); }
	public void sendPacket(Consumer<Packet<?>> sender) { throw new UnsupportedOperationException(); }
	public ServerPlayerConfigurationTask.Key getKey() { throw new UnsupportedOperationException(); }
	public SendResourcePackTask() {}
}
