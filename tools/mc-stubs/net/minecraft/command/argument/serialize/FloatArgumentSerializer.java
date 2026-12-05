package net.minecraft.command.argument.serialize;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.FloatArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.ArgumentHelper;
import net.minecraft.network.PacketByteBuf;

public class FloatArgumentSerializer implements ArgumentSerializer<FloatArgumentType, FloatArgumentSerializer.Properties> {
	public void writePacket(FloatArgumentSerializer.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public FloatArgumentSerializer.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public void writeJson(FloatArgumentSerializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
	public FloatArgumentSerializer.Properties getArgumentTypeProperties(FloatArgumentType floatArgumentType) { throw new UnsupportedOperationException(); }
	public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<FloatArgumentType> {
		public float min;
		public float max;
		public Properties(float min, float max) { throw new UnsupportedOperationException(); }
		public FloatArgumentType createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
		public ArgumentSerializer<FloatArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
		public Properties() {}
	}
}
