package net.minecraft.world.gen.heightprovider;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.YOffset;
import org.slf4j.Logger;

public class UniformHeightProvider extends HeightProvider {
	public static MapCodec<UniformHeightProvider> UNIFORM_CODEC;
	private static Logger LOGGER;
	private YOffset minOffset;
	private YOffset maxOffset;
	private LongSet warnedEmptyHeightRanges;
	public UniformHeightProvider(YOffset minOffset, YOffset maxOffset) { throw new UnsupportedOperationException(); }
	public static UniformHeightProvider create(YOffset minOffset, YOffset maxOffset) { throw new UnsupportedOperationException(); }
	public int get(Random random, HeightContext context) { throw new UnsupportedOperationException(); }
	public HeightProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public UniformHeightProvider() {}
}
