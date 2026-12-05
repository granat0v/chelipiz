package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import net.minecraft.world.gen.feature.PlacedFeature;

public class BiomePlacementModifier extends AbstractConditionalPlacementModifier {
	private static BiomePlacementModifier INSTANCE;
	public static MapCodec<BiomePlacementModifier> MODIFIER_CODEC;
	public BiomePlacementModifier() { throw new UnsupportedOperationException(); }
	public static BiomePlacementModifier of() { throw new UnsupportedOperationException(); }
	protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
}
