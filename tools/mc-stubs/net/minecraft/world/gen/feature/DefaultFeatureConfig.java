package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public class DefaultFeatureConfig implements FeatureConfig {
	public static DefaultFeatureConfig INSTANCE;
	public static Codec<DefaultFeatureConfig> CODEC;
}
