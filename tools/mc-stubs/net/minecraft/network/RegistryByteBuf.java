package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.registry.DynamicRegistryManager;
import java.util.function.Function;

public class RegistryByteBuf extends PacketByteBuf {
	private DynamicRegistryManager registryManager;
	public RegistryByteBuf(ByteBuf buf, DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	public static Function<ByteBuf, RegistryByteBuf> makeFactory(DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	public RegistryByteBuf() {}
}
