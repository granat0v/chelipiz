package net.minecraft.command.argument.serialize;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.LongArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.ArgumentHelper;
import net.minecraft.network.PacketByteBuf;

public class LongArgumentSerializer implements ArgumentSerializer<LongArgumentType, LongArgumentSerializer.Properties> {
	public void writePacket(LongArgumentSerializer.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public LongArgumentSerializer.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public void writeJson(LongArgumentSerializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
	public LongArgumentSerializer.Properties getArgumentTypeProperties(LongArgumentType longArgumentType) { throw new UnsupportedOperationException(); }
	public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<LongArgumentType> {
		public long min;
		public long max;
		public Properties(long min, long max) { throw new UnsupportedOperationException(); }
		public LongArgumentType createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
		public ArgumentSerializer<LongArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
		public Properties() {}
	}
}
