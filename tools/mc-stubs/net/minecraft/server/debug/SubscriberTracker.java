package net.minecraft.server.debug;

import net.minecraft.SharedConstants;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.debug.DebugSubscriptionType;
import java.util.*;

public class SubscriberTracker {
	private MinecraftServer server;
	private Map<DebugSubscriptionType<?>, List<ServerPlayerEntity>> subscribers;
	public SubscriberTracker(MinecraftServer server) { throw new UnsupportedOperationException(); }
	private List<ServerPlayerEntity> getSubscribers(DebugSubscriptionType<?> type) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void send(DebugSubscriptionType<?> type, Packet<?> packet) { throw new UnsupportedOperationException(); }
	public Set<DebugSubscriptionType<?>> getSubscribedTypes() { throw new UnsupportedOperationException(); }
	public boolean hasSubscriber(DebugSubscriptionType<?> type) { throw new UnsupportedOperationException(); }
	public boolean canSubscribe(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public SubscriberTracker() {}
}
