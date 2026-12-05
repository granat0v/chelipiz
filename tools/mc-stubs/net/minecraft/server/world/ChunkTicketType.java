package net.minecraft.server.world;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public record ChunkTicketType(long expiryTicks, int flags) {
	public static long NO_EXPIRATION;
	public static int SERIALIZE;
	public static int FOR_LOADING;
	public static int FOR_SIMULATION;
	public static int RESETS_IDLE_TIMEOUT;
	public static int CAN_EXPIRE_BEFORE_LOAD;
	public static ChunkTicketType PLAYER_SPAWN;
	public static ChunkTicketType SPAWN_SEARCH;
	public static ChunkTicketType DRAGON;
	public static ChunkTicketType PLAYER_LOADING;
	public static ChunkTicketType PLAYER_SIMULATION;
	public static ChunkTicketType FORCED;
	public static ChunkTicketType PORTAL;
	public static ChunkTicketType ENDER_PEARL;
	public static ChunkTicketType UNKNOWN;
	private static ChunkTicketType register(String id, long expiryTicks, int flags) { throw new UnsupportedOperationException(); }
	public boolean shouldSerialize() { throw new UnsupportedOperationException(); }
	public boolean isForLoading() { throw new UnsupportedOperationException(); }
	public boolean isForSimulation() { throw new UnsupportedOperationException(); }
	public boolean resetsIdleTimeout() { throw new UnsupportedOperationException(); }
	public boolean canExpireBeforeLoad() { throw new UnsupportedOperationException(); }
	public boolean canExpire() { throw new UnsupportedOperationException(); }
	public @interface Flags {
	}
}
