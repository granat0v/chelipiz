package net.minecraft.world.gen.heightprovider;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.YOffset;
import org.slf4j.Logger;

public class VeryBiasedToBottomHeightProvider extends HeightProvider {
	public static MapCodec<VeryBiasedToBottomHeightProvider> CODEC;
	private static Logger LOGGER;
	private YOffset minOffset;
	private YOffset maxOffset;
	private int inner;
	public VeryBiasedToBottomHeightProvider(YOffset minOffset, YOffset maxOffset, int inner) { throw new UnsupportedOperationException(); }
	public static VeryBiasedToBottomHeightProvider create(YOffset minOffset, YOffset maxOffset, int inner) { throw new UnsupportedOperationException(); }
	public int get(Random random, HeightContext context) { throw new UnsupportedOperationException(); }
	public HeightProviderType<?> getType() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public VeryBiasedToBottomHeightProvider() {}
}
