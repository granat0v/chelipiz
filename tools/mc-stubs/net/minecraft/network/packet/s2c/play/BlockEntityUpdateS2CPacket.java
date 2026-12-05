package net.minecraft.network.packet.s2c.play;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import java.util.function.BiFunction;

public class BlockEntityUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, BlockEntityUpdateS2CPacket> CODEC;
	private BlockPos pos;
	private BlockEntityType<?> blockEntityType;
	private NbtCompound nbt;
	public static BlockEntityUpdateS2CPacket create(BlockEntity blockEntity, BiFunction<BlockEntity, DynamicRegistryManager, NbtCompound> nbtGetter) { throw new UnsupportedOperationException(); }
	public static BlockEntityUpdateS2CPacket create(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket(BlockPos pos, BlockEntityType<?> blockEntityType, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public PacketType<BlockEntityUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public BlockEntityType<?> getBlockEntityType() { throw new UnsupportedOperationException(); }
	public NbtCompound getNbt() { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket() {}
}
