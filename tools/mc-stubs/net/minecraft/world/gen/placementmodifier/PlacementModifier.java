package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.Codec;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.Stream;

public abstract class PlacementModifier {
	public static Codec<PlacementModifier> CODEC;
	public abstract Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos);
	public abstract PlacementModifierType<?> getType();
}
