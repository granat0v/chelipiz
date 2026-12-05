package net.minecraft.util.profiling.jfr;

import net.minecraft.server.MinecraftServer;

public enum InstanceType {
	CLIENT, SERVER;
	InstanceType() {}
	private String name;
	InstanceType(String name) { throw new UnsupportedOperationException(); }
	public static InstanceType get(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
}
