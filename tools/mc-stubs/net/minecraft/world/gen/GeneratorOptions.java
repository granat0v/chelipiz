package net.minecraft.world.gen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.random.Random;
import org.apache.commons.lang3.StringUtils;
import java.util.Optional;
import java.util.OptionalLong;

public class GeneratorOptions {
	public static MapCodec<GeneratorOptions> CODEC;
	public static GeneratorOptions DEMO_OPTIONS;
	private long seed;
	private boolean generateStructures;
	private boolean bonusChest;
	private Optional<String> legacyCustomOptions;
	public GeneratorOptions(long seed, boolean generateStructures, boolean bonusChest) { throw new UnsupportedOperationException(); }
	public GeneratorOptions(long seed, boolean generateStructures, boolean bonusChest, Optional<String> legacyCustomOptions) { throw new UnsupportedOperationException(); }
	public static GeneratorOptions createRandom() { throw new UnsupportedOperationException(); }
	public static GeneratorOptions createTestWorld() { throw new UnsupportedOperationException(); }
	public long getSeed() { throw new UnsupportedOperationException(); }
	public boolean shouldGenerateStructures() { throw new UnsupportedOperationException(); }
	public boolean hasBonusChest() { throw new UnsupportedOperationException(); }
	public boolean isLegacyCustomizedType() { throw new UnsupportedOperationException(); }
	public GeneratorOptions withBonusChest(boolean bonusChest) { throw new UnsupportedOperationException(); }
	public GeneratorOptions withStructures(boolean structures) { throw new UnsupportedOperationException(); }
	public GeneratorOptions withSeed(OptionalLong seed) { throw new UnsupportedOperationException(); }
	public static OptionalLong parseSeed(String seed) { throw new UnsupportedOperationException(); }
	public static long getRandomSeed() { throw new UnsupportedOperationException(); }
	public GeneratorOptions() {}
}
