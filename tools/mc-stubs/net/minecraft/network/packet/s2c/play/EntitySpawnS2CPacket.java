package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.UUID;

public class EntitySpawnS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, EntitySpawnS2CPacket> CODEC;
	private int entityId;
	private UUID uuid;
	private EntityType<?> entityType;
	private double x;
	private double y;
	private double z;
	private Vec3d velocity;
	private byte pitch;
	private byte yaw;
	private byte headYaw;
	private int entityData;
	public EntitySpawnS2CPacket(Entity entity, EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public EntitySpawnS2CPacket(Entity entity, EntityTrackerEntry entityTrackerEntry, int entityData) { throw new UnsupportedOperationException(); }
	public EntitySpawnS2CPacket(Entity entity, int entityData, BlockPos pos) { throw new UnsupportedOperationException(); }
	public EntitySpawnS2CPacket(int entityId, UUID uuid, double x, double y, double z, float pitch, float yaw, EntityType<?> entityType, int entityData, Vec3d velocity, double headYaw) { throw new UnsupportedOperationException(); }
	public EntitySpawnS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntitySpawnS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public UUID getUuid() { throw new UnsupportedOperationException(); }
	public EntityType<?> getEntityType() { throw new UnsupportedOperationException(); }
	public double getX() { throw new UnsupportedOperationException(); }
	public double getY() { throw new UnsupportedOperationException(); }
	public double getZ() { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity() { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public float getHeadYaw() { throw new UnsupportedOperationException(); }
	public int getEntityData() { throw new UnsupportedOperationException(); }
	public EntitySpawnS2CPacket() {}
}
