package net.minecraft.network.packet.s2c.play;

import net.minecraft.command.argument.EntityAnchorArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class LookAtS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, LookAtS2CPacket> CODEC;
	private double targetX;
	private double targetY;
	private double targetZ;
	private int entityId;
	private EntityAnchorArgumentType.EntityAnchor selfAnchor;
	private EntityAnchorArgumentType.EntityAnchor targetAnchor;
	private boolean lookAtEntity;
	public LookAtS2CPacket(EntityAnchorArgumentType.EntityAnchor selfAnchor, double targetX, double targetY, double targetZ) { throw new UnsupportedOperationException(); }
	public LookAtS2CPacket(EntityAnchorArgumentType.EntityAnchor selfAnchor, Entity entity, EntityAnchorArgumentType.EntityAnchor targetAnchor) { throw new UnsupportedOperationException(); }
	public LookAtS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<LookAtS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public EntityAnchorArgumentType.EntityAnchor getSelfAnchor() { throw new UnsupportedOperationException(); }
	public Vec3d getTargetPosition(World world) { throw new UnsupportedOperationException(); }
	public LookAtS2CPacket() {}
}
