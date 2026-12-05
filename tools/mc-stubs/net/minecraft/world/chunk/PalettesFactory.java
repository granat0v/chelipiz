package net.minecraft.world.chunk;

import com.mojang.serialization.Codec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

public record PalettesFactory(PaletteProvider<BlockState> blockStatesStrategy, BlockState defaultBlockState, Codec<PalettedContainer<BlockState>> blockStatesContainerCodec, PaletteProvider<RegistryEntry<Biome>> biomeStrategy, RegistryEntry<Biome> defaultBiome, Codec<ReadableContainer<RegistryEntry<Biome>>> biomeContainerCodec) {
	public static PalettesFactory fromRegistryManager(DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	public PalettedContainer<BlockState> getBlockStateContainer() { throw new UnsupportedOperationException(); }
	public PalettedContainer<RegistryEntry<Biome>> getBiomeContainer() { throw new UnsupportedOperationException(); }
}
