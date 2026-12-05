package net.minecraft.world.gen.heightprovider;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.YOffset;

public abstract class HeightProvider {
	private static Codec<Either<YOffset, HeightProvider>> OFFSET_OR_HEIGHT_CODEC;
	public static Codec<HeightProvider> CODEC;
	public abstract int get(Random random, HeightContext context);
	public abstract HeightProviderType<?> getType();
}
