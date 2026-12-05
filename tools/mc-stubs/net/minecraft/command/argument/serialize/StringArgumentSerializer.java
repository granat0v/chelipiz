package net.minecraft.command.argument.serialize;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType.StringType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.network.PacketByteBuf;

public class StringArgumentSerializer implements ArgumentSerializer<StringArgumentType, StringArgumentSerializer.Properties> {
	public void writePacket(StringArgumentSerializer.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public StringArgumentSerializer.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public void writeJson(StringArgumentSerializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
	public StringArgumentSerializer.Properties getArgumentTypeProperties(StringArgumentType stringArgumentType) { throw new UnsupportedOperationException(); }
	public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<StringArgumentType> {
		public StringType type;
		public Properties(StringType type) { throw new UnsupportedOperationException(); }
		public StringArgumentType createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
		public ArgumentSerializer<StringArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
		public Properties() {}
	}
}
