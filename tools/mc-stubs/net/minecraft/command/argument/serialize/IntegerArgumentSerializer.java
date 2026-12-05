package net.minecraft.command.argument.serialize;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.ArgumentHelper;
import net.minecraft.network.PacketByteBuf;

public class IntegerArgumentSerializer implements ArgumentSerializer<IntegerArgumentType, IntegerArgumentSerializer.Properties> {
	public void writePacket(IntegerArgumentSerializer.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public IntegerArgumentSerializer.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public void writeJson(IntegerArgumentSerializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
	public IntegerArgumentSerializer.Properties getArgumentTypeProperties(IntegerArgumentType integerArgumentType) { throw new UnsupportedOperationException(); }
	public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<IntegerArgumentType> {
		public int min;
		public int max;
		public Properties(int min, int max) { throw new UnsupportedOperationException(); }
		public IntegerArgumentType createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
		public ArgumentSerializer<IntegerArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
		public Properties() {}
	}
}
