package net.minecraft.world.waypoint;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.network.packet.s2c.play.WaypointS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.Optional;

public interface ServerWaypoint extends Waypoint {
	public static final int AZIMUTH_THRESHOLD = 0;
	boolean hasWaypoint();
	Optional<WaypointTracker> createTracker(ServerPlayerEntity receiver);
	Waypoint.Config getWaypointConfig();
	static boolean cannotReceive(LivingEntity source, ServerPlayerEntity receiver) { throw new UnsupportedOperationException(); }
	static boolean canReceive(ChunkPos source, ServerPlayerEntity receiver) { throw new UnsupportedOperationException(); }
	static boolean shouldUseAzimuth(LivingEntity source, ServerPlayerEntity receiver) { throw new UnsupportedOperationException(); }
	class AzimuthWaypointTracker implements WaypointTracker {
		private LivingEntity source;
		private Waypoint.Config config;
		private ServerPlayerEntity receiver;
		private float azimuth;
		public AzimuthWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) { throw new UnsupportedOperationException(); }
		public boolean isInvalid() { throw new UnsupportedOperationException(); }
		public void track() { throw new UnsupportedOperationException(); }
		public void untrack() { throw new UnsupportedOperationException(); }
		public void update() { throw new UnsupportedOperationException(); }
		public AzimuthWaypointTracker() {}
	}
	interface ChebyshevDistanceValidatedTracker extends WaypointTracker {
		int getDistanceToOriginalPos();
		default boolean isInvalid() { throw new UnsupportedOperationException(); }
	}
	class ChunkWaypointTracker implements ChebyshevDistanceValidatedTracker {
		private LivingEntity source;
		private Waypoint.Config config;
		private ServerPlayerEntity receiver;
		private ChunkPos chunkPos;
		public ChunkWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) { throw new UnsupportedOperationException(); }
		public int getDistanceToOriginalPos() { throw new UnsupportedOperationException(); }
		public void track() { throw new UnsupportedOperationException(); }
		public void untrack() { throw new UnsupportedOperationException(); }
		public void update() { throw new UnsupportedOperationException(); }
		public boolean isInvalid() { throw new UnsupportedOperationException(); }
		public ChunkWaypointTracker() {}
	}
	interface ManhattanDistanceValidatedTracker extends WaypointTracker {
		int getDistanceToOriginalPos();
		default boolean isInvalid() { throw new UnsupportedOperationException(); }
	}
	class PositionalWaypointTracker implements ManhattanDistanceValidatedTracker {
		private LivingEntity source;
		private Waypoint.Config config;
		private ServerPlayerEntity receiver;
		private BlockPos pos;
		public PositionalWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) { throw new UnsupportedOperationException(); }
		public void track() { throw new UnsupportedOperationException(); }
		public void untrack() { throw new UnsupportedOperationException(); }
		public void update() { throw new UnsupportedOperationException(); }
		public int getDistanceToOriginalPos() { throw new UnsupportedOperationException(); }
		public boolean isInvalid() { throw new UnsupportedOperationException(); }
		public PositionalWaypointTracker() {}
	}
	interface WaypointTracker {
		void track();
		void untrack();
		void update();
		boolean isInvalid();
	}
}
