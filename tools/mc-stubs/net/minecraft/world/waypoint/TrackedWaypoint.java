package net.minecraft.world.waypoint;

import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.encoding.VarInts;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import org.apache.commons.lang3.function.TriFunction;
import org.slf4j.Logger;
import java.util.UUID;

public abstract class TrackedWaypoint implements Waypoint {
	static Logger LOGGER;
	public static PacketCodec<ByteBuf, TrackedWaypoint> PACKET_CODEC;
	protected Either<UUID, String> source;
	private Waypoint.Config config;
	private Type type;
	public TrackedWaypoint(Either<UUID, String> source, Waypoint.Config config, Type type) { throw new UnsupportedOperationException(); }
	public Either<UUID, String> getSource() { throw new UnsupportedOperationException(); }
	public abstract void handleUpdate(TrackedWaypoint waypoint);
	public void writeBuf(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public abstract void writeAdditionalDataToBuf(ByteBuf buf);
	private static TrackedWaypoint fromBuf(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public static TrackedWaypoint ofPos(UUID source, Waypoint.Config config, Vec3i pos) { throw new UnsupportedOperationException(); }
	public static TrackedWaypoint ofChunk(UUID source, Waypoint.Config config, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public static TrackedWaypoint ofAzimuth(UUID source, Waypoint.Config config, float azimuth) { throw new UnsupportedOperationException(); }
	public static TrackedWaypoint empty(UUID uuid) { throw new UnsupportedOperationException(); }
	public abstract double getRelativeYaw(World world, YawProvider yawProvider, EntityTickProgress tickProgress);
	public abstract Pitch getPitch(World world, PitchProvider cameraProvider, EntityTickProgress tickProgress);
	public abstract double squaredDistanceTo(Entity receiver);
	public Waypoint.Config getConfig() { throw new UnsupportedOperationException(); }
	static class Azimuth extends TrackedWaypoint {
		private float azimuth;
		public Azimuth(UUID source, Waypoint.Config config, float azimuth) { throw new UnsupportedOperationException(); }
		public Azimuth(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public void handleUpdate(TrackedWaypoint waypoint) { throw new UnsupportedOperationException(); }
		public void writeAdditionalDataToBuf(ByteBuf buf) { throw new UnsupportedOperationException(); }
		public double getRelativeYaw(World world, YawProvider yawProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public Pitch getPitch(World world, PitchProvider cameraProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public double squaredDistanceTo(Entity receiver) { throw new UnsupportedOperationException(); }
		public Azimuth() {}
	}
	static class ChunkBased extends TrackedWaypoint {
		private ChunkPos chunkPos;
		public ChunkBased(UUID source, Waypoint.Config config, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
		public ChunkBased(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public void handleUpdate(TrackedWaypoint waypoint) { throw new UnsupportedOperationException(); }
		public void writeAdditionalDataToBuf(ByteBuf buf) { throw new UnsupportedOperationException(); }
		private Vec3d getChunkCenterPos(double y) { throw new UnsupportedOperationException(); }
		public double getRelativeYaw(World world, YawProvider yawProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public Pitch getPitch(World world, PitchProvider cameraProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public double squaredDistanceTo(Entity receiver) { throw new UnsupportedOperationException(); }
		public ChunkBased() {}
	}
	static class Empty extends TrackedWaypoint {
		public Empty(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public Empty(UUID source) { throw new UnsupportedOperationException(); }
		public void handleUpdate(TrackedWaypoint waypoint) { throw new UnsupportedOperationException(); }
		public void writeAdditionalDataToBuf(ByteBuf buf) { throw new UnsupportedOperationException(); }
		public double getRelativeYaw(World world, YawProvider yawProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public Pitch getPitch(World world, PitchProvider cameraProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public double squaredDistanceTo(Entity receiver) { throw new UnsupportedOperationException(); }
		public Empty() {}
	}
	static class Positional extends TrackedWaypoint {
		private Vec3i pos;
		public Positional(UUID uuid, Waypoint.Config config, Vec3i pos) { throw new UnsupportedOperationException(); }
		public Positional(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public void handleUpdate(TrackedWaypoint waypoint) { throw new UnsupportedOperationException(); }
		public void writeAdditionalDataToBuf(ByteBuf buf) { throw new UnsupportedOperationException(); }
		private Vec3d getSourcePos(World world, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public double getRelativeYaw(World world, YawProvider yawProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public Pitch getPitch(World world, PitchProvider cameraProvider, EntityTickProgress tickProgress) { throw new UnsupportedOperationException(); }
		public double squaredDistanceTo(Entity receiver) { throw new UnsupportedOperationException(); }
		public Positional() {}
	}
	public enum Pitch {
		NONE, UP, DOWN;
	}
	public interface PitchProvider {
		Vec3d project(Vec3d sourcePos);
		double getPitch();
	}
	enum Type {
		EMPTY, VEC3I, CHUNK, AZIMUTH;
		Type() {}
		public TriFunction<Either<UUID, String>, Waypoint.Config, PacketByteBuf, TrackedWaypoint> factory;
		Type(TriFunction<Either<UUID, String>, Waypoint.Config, PacketByteBuf, TrackedWaypoint> factory) { throw new UnsupportedOperationException(); }
	}
	public interface YawProvider {
		float getCameraYaw();
		Vec3d getCameraPos();
	}
	public TrackedWaypoint() {}
}
