package net.minecraft.network.packet.s2c.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.waypoint.TrackedWaypoint;
import net.minecraft.world.waypoint.TrackedWaypointHandler;
import net.minecraft.world.waypoint.Waypoint;
import net.minecraft.world.waypoint.WaypointHandler;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;

public record WaypointS2CPacket(WaypointS2CPacket.Operation operation, TrackedWaypoint waypoint) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, WaypointS2CPacket> CODEC;
	public static WaypointS2CPacket untrack(UUID source) { throw new UnsupportedOperationException(); }
	public static WaypointS2CPacket trackPos(UUID source, Waypoint.Config config, Vec3i pos) { throw new UnsupportedOperationException(); }
	public static WaypointS2CPacket updatePos(UUID source, Waypoint.Config config, Vec3i pos) { throw new UnsupportedOperationException(); }
	public static WaypointS2CPacket trackChunk(UUID source, Waypoint.Config config, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public static WaypointS2CPacket updateChunk(UUID source, Waypoint.Config config, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public static WaypointS2CPacket trackAzimuth(UUID source, Waypoint.Config config, float azimuth) { throw new UnsupportedOperationException(); }
	public static WaypointS2CPacket updateAzimuth(UUID source, Waypoint.Config config, float azimuth) { throw new UnsupportedOperationException(); }
	public PacketType<WaypointS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public void apply(TrackedWaypointHandler handler) { throw new UnsupportedOperationException(); }
	static enum Operation {
		TRACK, UNTRACK, UPDATE;
		Operation() {}
		public BiConsumer<TrackedWaypointHandler, TrackedWaypoint> handler;
		public static IntFunction<WaypointS2CPacket.Operation> BY_INDEX;
		public static PacketCodec<ByteBuf, WaypointS2CPacket.Operation> PACKET_CODEC;
		Operation(BiConsumer<TrackedWaypointHandler, TrackedWaypoint> handler) { throw new UnsupportedOperationException(); }
	}
}
