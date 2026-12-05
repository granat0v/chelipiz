package net.minecraft.world.event;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

public class EntityPositionSource implements PositionSource {
	public static MapCodec<EntityPositionSource> CODEC;
	public static PacketCodec<ByteBuf, EntityPositionSource> PACKET_CODEC;
	private Either<Entity, Either<UUID, Integer>> source;
	private float yOffset;
	public EntityPositionSource(Entity entity, float yOffset) { throw new UnsupportedOperationException(); }
	public EntityPositionSource(Either<Entity, Either<UUID, Integer>> source, float yOffset) { throw new UnsupportedOperationException(); }
	public Optional<Vec3d> getPos(World world) { throw new UnsupportedOperationException(); }
	private void findEntityInWorld(World world) { throw new UnsupportedOperationException(); }
	public UUID getUuid() { throw new UnsupportedOperationException(); }
	private int getEntityId() { throw new UnsupportedOperationException(); }
	public PositionSourceType<EntityPositionSource> getType() { throw new UnsupportedOperationException(); }
	public static class Type implements PositionSourceType<EntityPositionSource> {
		public MapCodec<EntityPositionSource> getCodec() { throw new UnsupportedOperationException(); }
		public PacketCodec<ByteBuf, EntityPositionSource> getPacketCodec() { throw new UnsupportedOperationException(); }
	}
	public EntityPositionSource() {}
}
