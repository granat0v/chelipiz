package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MultifaceGrowthBlock;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class MultifaceGrowthFeatureConfig implements FeatureConfig {
	public static Codec<MultifaceGrowthFeatureConfig> CODEC;
	public MultifaceGrowthBlock block;
	public int searchRange;
	public boolean placeOnFloor;
	public boolean placeOnCeiling;
	public boolean placeOnWalls;
	public float spreadChance;
	public RegistryEntryList<Block> canPlaceOn;
	private ObjectArrayList<Direction> directions;
	private static DataResult<MultifaceGrowthBlock> validateBlock(Block block) { throw new UnsupportedOperationException(); }
	public MultifaceGrowthFeatureConfig(MultifaceGrowthBlock block, int searchRange, boolean placeOnFloor, boolean placeOnCeiling, boolean placeOnWalls, float spreadChance, RegistryEntryList<Block> canPlaceOn) { throw new UnsupportedOperationException(); }
	public List<Direction> shuffleDirections(Random random, Direction excluded) { throw new UnsupportedOperationException(); }
	public List<Direction> shuffleDirections(Random random) { throw new UnsupportedOperationException(); }
	public MultifaceGrowthFeatureConfig() {}
}
