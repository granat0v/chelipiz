package net.minecraft.server.world;

import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.Set;

public final class PlayerChunkWatchingManager {
	private Object2BooleanMap<ServerPlayerEntity> watchingPlayers;
	public Set<ServerPlayerEntity> getPlayersWatchingChunk() { throw new UnsupportedOperationException(); }
	public void add(ServerPlayerEntity player, boolean inactive) { throw new UnsupportedOperationException(); }
	public void remove(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void disableWatch(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void enableWatch(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isWatchInactive(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isWatchDisabled(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
}
