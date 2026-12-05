package net.minecraft.network.packet.c2s.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.Vec3d;

public abstract class PlayerMoveC2SPacket implements Packet<ServerPlayPacketListener> {
	private static int CHANGE_POSITION_FLAG;
	private static int CHANGE_LOOK_FLAG;
	protected double x;
	protected double y;
	protected double z;
	protected float yaw;
	protected float pitch;
	protected boolean onGround;
	protected boolean horizontalCollision;
	protected boolean changePosition;
	protected boolean changeLook;
	static int toFlag(boolean changePosition, boolean changeLook) { throw new UnsupportedOperationException(); }
	static boolean changePosition(int flag) { throw new UnsupportedOperationException(); }
	static boolean changeLook(int flag) { throw new UnsupportedOperationException(); }
	public PlayerMoveC2SPacket(double x, double y, double z, float yaw, float pitch, boolean onGround, boolean horizontalCollision, boolean changePosition, boolean changeLook) { throw new UnsupportedOperationException(); }
	public abstract PacketType<? extends PlayerMoveC2SPacket> getPacketType();
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public double getX(double currentX) { throw new UnsupportedOperationException(); }
	public double getY(double currentY) { throw new UnsupportedOperationException(); }
	public double getZ(double currentZ) { throw new UnsupportedOperationException(); }
	public float getYaw(float currentYaw) { throw new UnsupportedOperationException(); }
	public float getPitch(float currentPitch) { throw new UnsupportedOperationException(); }
	public boolean isOnGround() { throw new UnsupportedOperationException(); }
	public boolean horizontalCollision() { throw new UnsupportedOperationException(); }
	public boolean changesPosition() { throw new UnsupportedOperationException(); }
	public boolean changesLook() { throw new UnsupportedOperationException(); }
	public static class Full extends PlayerMoveC2SPacket {
		public static PacketCodec<PacketByteBuf, PlayerMoveC2SPacket.Full> CODEC;
		public Full(Vec3d pos, float yaw, float pitch, boolean onGround, boolean horizontalCollision) { throw new UnsupportedOperationException(); }
		public Full(double x, double y, double z, float yaw, float pitch, boolean onGround, boolean horizontalCollision) { throw new UnsupportedOperationException(); }
		private static PlayerMoveC2SPacket.Full read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PacketType<PlayerMoveC2SPacket.Full> getPacketType() { throw new UnsupportedOperationException(); }
		public Full() {}
	}
	public static class LookAndOnGround extends PlayerMoveC2SPacket {
		public static PacketCodec<PacketByteBuf, PlayerMoveC2SPacket.LookAndOnGround> CODEC;
		public LookAndOnGround(float yaw, float pitch, boolean onGround, boolean horizontalCollision) { throw new UnsupportedOperationException(); }
		private static PlayerMoveC2SPacket.LookAndOnGround read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PacketType<PlayerMoveC2SPacket.LookAndOnGround> getPacketType() { throw new UnsupportedOperationException(); }
		public LookAndOnGround() {}
	}
	public static class OnGroundOnly extends PlayerMoveC2SPacket {
		public static PacketCodec<PacketByteBuf, PlayerMoveC2SPacket.OnGroundOnly> CODEC;
		public OnGroundOnly(boolean onGround, boolean horizontalCollision) { throw new UnsupportedOperationException(); }
		private static PlayerMoveC2SPacket.OnGroundOnly read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PacketType<PlayerMoveC2SPacket.OnGroundOnly> getPacketType() { throw new UnsupportedOperationException(); }
		public OnGroundOnly() {}
	}
	public static class PositionAndOnGround extends PlayerMoveC2SPacket {
		public static PacketCodec<PacketByteBuf, PlayerMoveC2SPacket.PositionAndOnGround> CODEC;
		public PositionAndOnGround(Vec3d pos, boolean onGround, boolean horizontalCollision) { throw new UnsupportedOperationException(); }
		public PositionAndOnGround(double x, double y, double z, boolean onGround, boolean horizontalCollision) { throw new UnsupportedOperationException(); }
		private static PlayerMoveC2SPacket.PositionAndOnGround read(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PacketType<PlayerMoveC2SPacket.PositionAndOnGround> getPacketType() { throw new UnsupportedOperationException(); }
		public PositionAndOnGround() {}
	}
	public PlayerMoveC2SPacket() {}
}
