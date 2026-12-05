package net.minecraft.world.chunk;

import net.minecraft.block.BlockState;
import net.minecraft.fluid.FluidState;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSupplier;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import java.util.function.Predicate;

public class ChunkSection {
	public static int SIZE;
	public static int SIZE_BITS;
	public static int BLOCK_COUNT;
	public static int BIOME_COORD_BITS;
	private static int BIOME_GRID_SIZE;
	private short nonEmptyBlockCount;
	private short randomTickableBlockCount;
	private short nonEmptyFluidCount;
	private PalettedContainer<BlockState> blockStateContainer;
	private ReadableContainer<RegistryEntry<Biome>> biomeContainer;
	public ChunkSection(ChunkSection source) { throw new UnsupportedOperationException(); }
	public ChunkSection(PalettedContainer<BlockState> blockStateContainer, ReadableContainer<RegistryEntry<Biome>> biomeContainer) { throw new UnsupportedOperationException(); }
	public ChunkSection(PalettesFactory palettesFactory) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void lock() { throw new UnsupportedOperationException(); }
	public void unlock() { throw new UnsupportedOperationException(); }
	public BlockState setBlockState(int x, int y, int z, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState setBlockState(int x, int y, int z, BlockState state, boolean lock) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean hasRandomTicks() { throw new UnsupportedOperationException(); }
	public boolean hasRandomBlockTicks() { throw new UnsupportedOperationException(); }
	public boolean hasRandomFluidTicks() { throw new UnsupportedOperationException(); }
	public void calculateCounts() { throw new UnsupportedOperationException(); }
	public PalettedContainer<BlockState> getBlockStateContainer() { throw new UnsupportedOperationException(); }
	public ReadableContainer<RegistryEntry<Biome>> getBiomeContainer() { throw new UnsupportedOperationException(); }
	public void readDataPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public void readBiomePacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public void toPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public int getPacketSize() { throw new UnsupportedOperationException(); }
	public boolean hasAny(Predicate<BlockState> predicate) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Biome> getBiome(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void populateBiomes(BiomeSupplier biomeSupplier, MultiNoiseUtil.MultiNoiseSampler sampler, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public ChunkSection copy() { throw new UnsupportedOperationException(); }
	public ChunkSection() {}
}
