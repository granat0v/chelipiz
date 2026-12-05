package net.minecraft.world.debug.data;

import net.minecraft.block.Block;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;

public record BeeHiveDebugData(Block type, int occupantCount, int honeyLevel, boolean sedated) {
	public static PacketCodec<RegistryByteBuf, BeeHiveDebugData> PACKET_CODEC;
	public static BeeHiveDebugData fromBeehive(BeehiveBlockEntity beehive) { throw new UnsupportedOperationException(); }
}
