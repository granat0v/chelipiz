package net.minecraft.world.gen.foliage;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class FoliagePlacerType<P> {
	public static FoliagePlacerType<BlobFoliagePlacer> BLOB_FOLIAGE_PLACER;
	public static FoliagePlacerType<SpruceFoliagePlacer> SPRUCE_FOLIAGE_PLACER;
	public static FoliagePlacerType<PineFoliagePlacer> PINE_FOLIAGE_PLACER;
	public static FoliagePlacerType<AcaciaFoliagePlacer> ACACIA_FOLIAGE_PLACER;
	public static FoliagePlacerType<BushFoliagePlacer> BUSH_FOLIAGE_PLACER;
	public static FoliagePlacerType<LargeOakFoliagePlacer> FANCY_FOLIAGE_PLACER;
	public static FoliagePlacerType<JungleFoliagePlacer> JUNGLE_FOLIAGE_PLACER;
	public static FoliagePlacerType<MegaPineFoliagePlacer> MEGA_PINE_FOLIAGE_PLACER;
	public static FoliagePlacerType<DarkOakFoliagePlacer> DARK_OAK_FOLIAGE_PLACER;
	public static FoliagePlacerType<RandomSpreadFoliagePlacer> RANDOM_SPREAD_FOLIAGE_PLACER;
	public static FoliagePlacerType<CherryFoliagePlacer> CHERRY_FOLIAGE_PLACER;
	private MapCodec<P> codec;
	private static <P extends FoliagePlacer>FoliagePlacerType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public FoliagePlacerType(MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public MapCodec<P> getCodec() { throw new UnsupportedOperationException(); }
	public FoliagePlacerType() {}
}
