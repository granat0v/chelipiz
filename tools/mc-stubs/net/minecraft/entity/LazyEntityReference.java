package net.minecraft.entity;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.server.ServerConfigHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Uuids;
import net.minecraft.world.World;
import net.minecraft.world.entity.EntityQueriable;
import net.minecraft.world.entity.UniquelyIdentifiable;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.UUID;

public final class LazyEntityReference<StoredEntityType> {
	private static Codec<? extends LazyEntityReference<?>> CODEC;
	private static PacketCodec<ByteBuf, ? extends LazyEntityReference<?>> PACKET_CODEC;
	private Either<UUID, StoredEntityType> value;
	public static <Type extends UniquelyIdentifiable>Codec<LazyEntityReference<Type>> createCodec() { throw new UnsupportedOperationException(); }
	public static <Type extends UniquelyIdentifiable>PacketCodec<ByteBuf, LazyEntityReference<Type>> createPacketCodec() { throw new UnsupportedOperationException(); }
	public LazyEntityReference(StoredEntityType value) { throw new UnsupportedOperationException(); }
	public LazyEntityReference(UUID value) { throw new UnsupportedOperationException(); }
	public static <T extends UniquelyIdentifiable>LazyEntityReference<T> of(T object) { throw new UnsupportedOperationException(); }
	public static <T extends UniquelyIdentifiable>LazyEntityReference<T> ofUUID(UUID uuid) { throw new UnsupportedOperationException(); }
	public UUID getUuid() { throw new UnsupportedOperationException(); }
	public StoredEntityType resolve(EntityQueriable<? extends UniquelyIdentifiable> world, Class<StoredEntityType> type) { throw new UnsupportedOperationException(); }
	public StoredEntityType getEntityByClass(World world, Class<StoredEntityType> clazz) { throw new UnsupportedOperationException(); }
	private StoredEntityType cast(UniquelyIdentifiable entity, Class<StoredEntityType> clazz) { throw new UnsupportedOperationException(); }
	public boolean uuidEquals(StoredEntityType other) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView view, String key) { throw new UnsupportedOperationException(); }
	public static void writeData(LazyEntityReference<?> entityRef, WriteView view, String key) { throw new UnsupportedOperationException(); }
	public static <StoredEntityType extends UniquelyIdentifiable>StoredEntityType resolve(LazyEntityReference<StoredEntityType> entity, World world, Class<StoredEntityType> type) { throw new UnsupportedOperationException(); }
	public static Entity getEntity(LazyEntityReference<Entity> entityReference, World world) { throw new UnsupportedOperationException(); }
	public static LivingEntity getLivingEntity(LazyEntityReference<LivingEntity> livingReference, World world) { throw new UnsupportedOperationException(); }
	public static PlayerEntity getPlayerEntity(LazyEntityReference<PlayerEntity> playerReference, World world) { throw new UnsupportedOperationException(); }
	public static <StoredEntityType extends UniquelyIdentifiable>LazyEntityReference<StoredEntityType> fromData(ReadView view, String key) { throw new UnsupportedOperationException(); }
	public static <StoredEntityType extends UniquelyIdentifiable>LazyEntityReference<StoredEntityType> fromDataOrPlayerName(ReadView view, String key, World world) { throw new UnsupportedOperationException(); }
	public boolean equals(Object object) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public LazyEntityReference() {}
}
