package net.minecraft.world.gen.surfacebuilder;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.noise.NoiseParametersKeys;

public class VanillaSurfaceRules {
	private static MaterialRules.MaterialRule AIR;
	private static MaterialRules.MaterialRule BEDROCK;
	private static MaterialRules.MaterialRule WHITE_TERRACOTTA;
	private static MaterialRules.MaterialRule ORANGE_TERRACOTTA;
	private static MaterialRules.MaterialRule TERRACOTTA;
	private static MaterialRules.MaterialRule RED_SAND;
	private static MaterialRules.MaterialRule RED_SANDSTONE;
	private static MaterialRules.MaterialRule STONE;
	private static MaterialRules.MaterialRule DEEPSLATE;
	private static MaterialRules.MaterialRule DIRT;
	private static MaterialRules.MaterialRule PODZOL;
	private static MaterialRules.MaterialRule COARSE_DIRT;
	private static MaterialRules.MaterialRule MYCELIUM;
	private static MaterialRules.MaterialRule GRASS_BLOCK;
	private static MaterialRules.MaterialRule CALCITE;
	private static MaterialRules.MaterialRule GRAVEL;
	private static MaterialRules.MaterialRule SAND;
	private static MaterialRules.MaterialRule SANDSTONE;
	private static MaterialRules.MaterialRule PACKED_ICE;
	private static MaterialRules.MaterialRule SNOW_BLOCK;
	private static MaterialRules.MaterialRule MUD;
	private static MaterialRules.MaterialRule POWDER_SNOW;
	private static MaterialRules.MaterialRule ICE;
	private static MaterialRules.MaterialRule WATER;
	private static MaterialRules.MaterialRule LAVA;
	private static MaterialRules.MaterialRule NETHERRACK;
	private static MaterialRules.MaterialRule SOUL_SAND;
	private static MaterialRules.MaterialRule SOUL_SOIL;
	private static MaterialRules.MaterialRule BASALT;
	private static MaterialRules.MaterialRule BLACKSTONE;
	private static MaterialRules.MaterialRule WARPED_WART_BLOCK;
	private static MaterialRules.MaterialRule WARPED_NYLIUM;
	private static MaterialRules.MaterialRule NETHER_WART_BLOCK;
	private static MaterialRules.MaterialRule CRIMSON_NYLIUM;
	private static MaterialRules.MaterialRule END_STONE;
	private static MaterialRules.MaterialRule block(Block block) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule createOverworldSurfaceRule() { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule createDefaultRule(boolean surface, boolean bedrockRoof, boolean bedrockFloor) { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule createNetherSurfaceRule() { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule getEndStoneRule() { throw new UnsupportedOperationException(); }
	public static MaterialRules.MaterialRule getAirRule() { throw new UnsupportedOperationException(); }
	private static MaterialRules.MaterialCondition surfaceNoiseThreshold(double min) { throw new UnsupportedOperationException(); }
}
