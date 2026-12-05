package net.minecraft.server.network;

import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.config.CodeOfConductS2CPacket;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SendCodeOfConductTask implements ServerPlayerConfigurationTask {
	public static ServerPlayerConfigurationTask.Key KEY;
	private Supplier<String> textSupplier;
	public SendCodeOfConductTask(Supplier<String> textSupplier) { throw new UnsupportedOperationException(); }
	public void sendPacket(Consumer<Packet<?>> sender) { throw new UnsupportedOperationException(); }
	public ServerPlayerConfigurationTask.Key getKey() { throw new UnsupportedOperationException(); }
	public SendCodeOfConductTask() {}
}
