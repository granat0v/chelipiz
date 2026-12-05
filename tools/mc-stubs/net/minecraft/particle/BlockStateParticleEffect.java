package net.minecraft.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.particle.v1.FabricBlockStateParticleEffect;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;

public class BlockStateParticleEffect implements ParticleEffect, FabricBlockStateParticleEffect {
	private static Codec<BlockState> BLOCK_STATE_CODEC;
	private ParticleType<BlockStateParticleEffect> type;
	private BlockState blockState;
	public BlockStateParticleEffect(ParticleType<BlockStateParticleEffect> type, BlockState blockState) { throw new UnsupportedOperationException(); }
	public static MapCodec<BlockStateParticleEffect> createCodec(ParticleType<BlockStateParticleEffect> type) { throw new UnsupportedOperationException(); }
	public static PacketCodec<? super RegistryByteBuf, BlockStateParticleEffect> createPacketCodec(ParticleType<BlockStateParticleEffect> type) { throw new UnsupportedOperationException(); }
	public ParticleType<BlockStateParticleEffect> getType() { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	public BlockStateParticleEffect() {}
}
