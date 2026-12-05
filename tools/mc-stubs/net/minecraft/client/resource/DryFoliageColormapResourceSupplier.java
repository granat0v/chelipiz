package net.minecraft.client.resource;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.RawTextureDataLoader;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SinglePreparationResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.world.biome.DryFoliageColors;
import java.io.IOException;

public class DryFoliageColormapResourceSupplier extends SinglePreparationResourceReloader<int[]> {
	private static Identifier DRY_FOLIAGE_COLORMAP;
	protected int[] prepare(ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	protected void apply(int[] is, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
}
