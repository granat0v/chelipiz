package net.minecraft.server.dedicated.management;

import net.minecraft.server.dedicated.MinecraftDedicatedServer;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class DedicatedServerSubmitter implements Submitter {
	private MinecraftDedicatedServer server;
	public DedicatedServerSubmitter(MinecraftDedicatedServer server) { throw new UnsupportedOperationException(); }
	public <V>CompletableFuture<V> submit(Supplier<V> task) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Void> submit(Runnable task) { throw new UnsupportedOperationException(); }
	public DedicatedServerSubmitter() {}
}
