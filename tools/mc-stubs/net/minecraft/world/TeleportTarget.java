package net.minecraft.world;

import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.Set;

public record TeleportTarget(ServerWorld world, Vec3d position, Vec3d velocity, float yaw, float pitch, boolean missingRespawnBlock, boolean asPassenger, Set<PositionFlag> relatives, PostDimensionTransition postTeleportTransition) {
	public static PostDimensionTransition NO_OP;
	public static PostDimensionTransition SEND_TRAVEL_THROUGH_PORTAL_PACKET;
	public static PostDimensionTransition ADD_PORTAL_CHUNK_TICKET;
	public static TeleportTarget noRespawnPointSet(ServerPlayerEntity player, PostDimensionTransition postDimensionTransition) { throw new UnsupportedOperationException(); }
	public static TeleportTarget missingSpawnBlock(ServerPlayerEntity player, PostDimensionTransition postDimensionTransition) { throw new UnsupportedOperationException(); }
	public TeleportTarget withRotation(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public TeleportTarget withPosition(Vec3d position) { throw new UnsupportedOperationException(); }
	public TeleportTarget withAsPassenger() { throw new UnsupportedOperationException(); }
	private static void sendTravelThroughPortalPacket(Entity entity) { throw new UnsupportedOperationException(); }
	private static void addPortalChunkTicket(Entity entity) { throw new UnsupportedOperationException(); }
	private static Vec3d getWorldSpawnPos(ServerWorld world, Entity entity) { throw new UnsupportedOperationException(); }
	public interface PostDimensionTransition {
		void onTransition(Entity entity);
		default PostDimensionTransition then(PostDimensionTransition next) { throw new UnsupportedOperationException(); }
	}
}
