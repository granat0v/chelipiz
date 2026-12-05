package net.minecraft.world.gen.root;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class RootPlacerType<P> {
	public static RootPlacerType<MangroveRootPlacer> MANGROVE_ROOT_PLACER;
	private MapCodec<P> codec;
	private static <P extends RootPlacer>RootPlacerType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public RootPlacerType(MapCodec<P> codec) { throw new UnsupportedOperationException(); }
	public MapCodec<P> getCodec() { throw new UnsupportedOperationException(); }
	public RootPlacerType() {}
}
