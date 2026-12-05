package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resource.waypoint.WaypointStyleAsset;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.waypoint.WaypointStyle;
import net.minecraft.world.waypoint.WaypointStyles;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class WaypointStyleProvider implements DataProvider {
	private static int DEFAULT_SPRITE_WIDTH;
	private static int BOWTIE_SPRITE_WIDTH;
	private static int SPRITE_SHEET_HEIGHT;
	private DataOutput.PathResolver pathResolver;
	public WaypointStyleProvider(DataOutput output) { throw new UnsupportedOperationException(); }
	private static void bootstrap(BiConsumer<RegistryKey<WaypointStyle>, WaypointStyleAsset> consumer) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public WaypointStyleProvider() {}
}
