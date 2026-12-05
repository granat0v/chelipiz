package net.minecraft.command.argument.serialize;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.network.PacketByteBuf;
import java.util.function.Function;
import java.util.function.Supplier;

public class ConstantArgumentSerializer<A> implements ArgumentSerializer<A, ConstantArgumentSerializer<A>.Properties> {
	private ConstantArgumentSerializer<A>.Properties properties;
	public ConstantArgumentSerializer(Function<CommandRegistryAccess, A> typeSupplier) { throw new UnsupportedOperationException(); }
	public static <T extends ArgumentType<?>>ConstantArgumentSerializer<T> of(Supplier<T> typeSupplier) { throw new UnsupportedOperationException(); }
	public static <T extends ArgumentType<?>>ConstantArgumentSerializer<T> of(Function<CommandRegistryAccess, T> typeSupplier) { throw new UnsupportedOperationException(); }
	public void writePacket(ConstantArgumentSerializer<A>.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public void writeJson(ConstantArgumentSerializer<A>.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
	public ConstantArgumentSerializer<A>.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
	public ConstantArgumentSerializer<A>.Properties getArgumentTypeProperties(A argumentType) { throw new UnsupportedOperationException(); }
	public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<A> {
		private Function<CommandRegistryAccess, A> typeSupplier;
		public Properties(Function<CommandRegistryAccess, A> typeSupplier) { throw new UnsupportedOperationException(); }
		public A createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
		public ArgumentSerializer<A, ?> getSerializer() { throw new UnsupportedOperationException(); }
		public Properties() {}
	}
	public ConstantArgumentSerializer() {}
}
