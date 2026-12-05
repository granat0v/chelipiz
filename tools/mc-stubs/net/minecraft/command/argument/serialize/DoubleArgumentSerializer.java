package net.minecraft.command.argument.serialize;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.ArgumentHelper;
import net.minecraft.network.PacketByteBuf;

public class DoubleArgumentSerializer implements ArgumentSerializer<DoubleArgumentType, DoubleArgumentSerializer.Properties> {
	public void writePacket(DoubleArgumentSerializer.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public DoubleArgumentSerializer.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public void writeJson(DoubleArgumentSerializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
	public DoubleArgumentSerializer.Properties getArgumentTypeProperties(DoubleArgumentType doubleArgumentType) { throw new UnsupportedOperationException(); }
	public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<DoubleArgumentType> {
		public double min;
		public double max;
		public Properties(double min, double max) { throw new UnsupportedOperationException(); }
		public DoubleArgumentType createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
		public ArgumentSerializer<DoubleArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
		public Properties() {}
	}
}
