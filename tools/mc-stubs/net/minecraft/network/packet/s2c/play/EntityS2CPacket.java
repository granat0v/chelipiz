package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public abstract class EntityS2CPacket implements Packet<ClientPlayPacketListener> {
	protected int id;
	protected short deltaX;
	protected short deltaY;
	protected short deltaZ;
	protected byte yaw;
	protected byte pitch;
	protected boolean onGround;
	protected boolean rotate;
	protected boolean positionChanged;
	public EntityS2CPacket(int entityId, short deltaX, short deltaY, short deltaZ, byte yaw, byte pitch, boolean onGround, boolean rotate, boolean positionChanged) { throw new UnsupportedOperationException(); }
	public abstract PacketType<? extends EntityS2CPacket> getPacketType();
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Entity getEntity(World world) { throw new UnsupportedOperationException(); }
	public short getDeltaX() { throw new UnsupportedOperationException(); }
	public short getDeltaY() { throw new UnsupportedOperationException(); }
	public short getDeltaZ() { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public boolean hasRotation() { throw new UnsupportedOperationException(); }
	public boolean isPositionChanged() { throw new UnsupportedOperationException(); }
	public boolean isOnGround() { throw new UnsupportedOperationException(); }
	public static class MoveRelative extends EntityS2CPacket {
		public static PacketCodec<PacketByteBuf, EntityS2CPacket.MoveRelative> CODEC;
		public MoveRelative(int entityId, short deltaX, short deltaY, short deltaZ, boolean onGround) { throw new UnsupportedOperationException(); }
		private static EntityS2CPacket.MoveRelative read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PacketType<EntityS2CPacket.MoveRelative> getPacketType() { throw new UnsupportedOperationException(); }
		public MoveRelative() {}
	}
	public static class Rotate extends EntityS2CPacket {
		public static PacketCodec<PacketByteBuf, EntityS2CPacket.Rotate> CODEC;
		public Rotate(int entityId, byte yaw, byte pitch, boolean onGround) { throw new UnsupportedOperationException(); }
		private static EntityS2CPacket.Rotate read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PacketType<EntityS2CPacket.Rotate> getPacketType() { throw new UnsupportedOperationException(); }
		public Rotate() {}
	}
	public static class RotateAndMoveRelative extends EntityS2CPacket {
		public static PacketCodec<PacketByteBuf, EntityS2CPacket.RotateAndMoveRelative> CODEC;
		public RotateAndMoveRelative(int entityId, short deltaX, short deltaY, short deltaZ, byte yaw, byte pitch, boolean onGround) { throw new UnsupportedOperationException(); }
		private static EntityS2CPacket.RotateAndMoveRelative read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PacketType<EntityS2CPacket.RotateAndMoveRelative> getPacketType() { throw new UnsupportedOperationException(); }
		public RotateAndMoveRelative() {}
	}
	public EntityS2CPacket() {}
}
