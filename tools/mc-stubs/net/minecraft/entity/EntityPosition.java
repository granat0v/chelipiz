package net.minecraft.entity;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.TeleportTarget;
import java.util.Set;

public record EntityPosition(Vec3d position, Vec3d deltaMovement, float yaw, float pitch) {
	public static PacketCodec<PacketByteBuf, EntityPosition> PACKET_CODEC;
	public static EntityPosition fromEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public EntityPosition withRotation(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public static EntityPosition fromTeleportTarget(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	public static EntityPosition apply(EntityPosition currentPos, EntityPosition newPos, Set<PositionFlag> flags) { throw new UnsupportedOperationException(); }
	private static double resolve(double delta, double value, Set<PositionFlag> flags, PositionFlag deltaFlag) { throw new UnsupportedOperationException(); }
}
