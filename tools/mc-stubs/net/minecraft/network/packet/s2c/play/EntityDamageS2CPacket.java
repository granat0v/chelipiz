package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.Optional;

public record EntityDamageS2CPacket(int entityId, RegistryEntry<DamageType> sourceType, int sourceCauseId, int sourceDirectId, Optional<Vec3d> sourcePosition) implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, EntityDamageS2CPacket> CODEC;
	private static void writeOffsetVarInt(PacketByteBuf buf, int value) { throw new UnsupportedOperationException(); }
	private static int readOffsetVarInt(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntityDamageS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public DamageSource createDamageSource(World world) { throw new UnsupportedOperationException(); }
}
