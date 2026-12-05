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

public class EntitySetHeadYawS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, EntitySetHeadYawS2CPacket> CODEC;
	private int entityId;
	private byte headYaw;
	public EntitySetHeadYawS2CPacket(Entity entity, byte headYaw) { throw new UnsupportedOperationException(); }
	public EntitySetHeadYawS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntitySetHeadYawS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Entity getEntity(World world) { throw new UnsupportedOperationException(); }
	public float getHeadYaw() { throw new UnsupportedOperationException(); }
	public EntitySetHeadYawS2CPacket() {}
}
