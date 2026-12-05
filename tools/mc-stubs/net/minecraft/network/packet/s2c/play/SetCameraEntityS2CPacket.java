package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class SetCameraEntityS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, SetCameraEntityS2CPacket> CODEC;
	private int entityId;
	public SetCameraEntityS2CPacket(Entity entity) { throw new UnsupportedOperationException(); }
	public SetCameraEntityS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<SetCameraEntityS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Entity getEntity(World world) { throw new UnsupportedOperationException(); }
	public SetCameraEntityS2CPacket() {}
}
