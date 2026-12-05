package net.minecraft.world.gen.chunk.placement;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface StructurePlacementType<SP> {
	public static final StructurePlacementType<RandomSpreadStructurePlacement> RANDOM_SPREAD = null;
	public static final StructurePlacementType<ConcentricRingsStructurePlacement> CONCENTRIC_RINGS = null;
	MapCodec<SP> codec();
	private static <SP extends StructurePlacement>StructurePlacementType<SP> register(String id, MapCodec<SP> codec) { throw new UnsupportedOperationException(); }
}
