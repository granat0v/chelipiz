package net.minecraft.client.realms.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.realms.dto.RealmsServer;
import java.util.*;

public class RealmsServerFilterer implements Iterable<RealmsServer> {
	private MinecraftClient client;
	private Set<RealmsServer> removedServers;
	private List<RealmsServer> sortedServers;
	public RealmsServerFilterer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void filterAndSort(List<RealmsServer> servers) { throw new UnsupportedOperationException(); }
	public void remove(RealmsServer server) { throw new UnsupportedOperationException(); }
	public Iterator<RealmsServer> iterator() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public RealmsServerFilterer() {}
}
