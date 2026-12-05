package net.minecraft.network.packet.c2s.play;

import net.minecraft.entity.Entity;
import net.minecraft.entity.vehicle.CommandBlockMinecartEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.world.CommandBlockExecutor;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class UpdateCommandBlockMinecartC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdateCommandBlockMinecartC2SPacket> CODEC;
	private int entityId;
	private String command;
	private boolean trackOutput;
	public UpdateCommandBlockMinecartC2SPacket(int entityId, String command, boolean trackOutput) { throw new UnsupportedOperationException(); }
	public UpdateCommandBlockMinecartC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdateCommandBlockMinecartC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public CommandBlockExecutor getMinecartCommandExecutor(World world) { throw new UnsupportedOperationException(); }
	public String getCommand() { throw new UnsupportedOperationException(); }
	public boolean shouldTrackOutput() { throw new UnsupportedOperationException(); }
	public UpdateCommandBlockMinecartC2SPacket() {}
}
