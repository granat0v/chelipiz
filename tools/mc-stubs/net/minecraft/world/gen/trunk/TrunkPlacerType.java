package net.minecraft.world.gen.trunk;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class TrunkPlacerType<P> {
	public static TrunkPlacerType<StraightTrunkPlacer> STRAIGHT_TRUNK_PLACER;
	public static TrunkPlacerType<ForkingTrunkPlacer> FORKING_TRUNK_PLACER;
	public static TrunkPlacerType<GiantTrunkPlacer> GIANT_TRUNK_PLACER;
	public static TrunkPlacerType<MegaJungleTrunkPlacer> MEGA_JUNGLE_TRUNK_PLACER;
	public static TrunkPlacerType<DarkOakTrunkPlacer> DARK_OAK_TRUNK_PLACER;
	public static TrunkPlacerType<LargeOakTrunkPlacer> FANCY_TRUNK_PLACER;
	public static TrunkPlacerType<BendingTrunkPlacer> BENDING_TRUNK_PLACER;
	public static TrunkPlacerType<UpwardsBranchingTrunkPlacer> UPWARDS_BRANCHING_TRUNK_PLACER;
	public static TrunkPlacerType<CherryTrunkPlacer> CHERRY_TRUNK_PLACER;
	private MapCodec<P> codec;
	private static <P extends TrunkPlacer>TrunkPlacerType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public TrunkPlacerType(MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public MapCodec<P> getCodec() { throw new UnsupportedOperationException(); }
	public TrunkPlacerType() {}
}
