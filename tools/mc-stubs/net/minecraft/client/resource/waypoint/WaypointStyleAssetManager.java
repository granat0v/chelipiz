package net.minecraft.client.resource.waypoint;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.registry.RegistryKey;
import net.minecraft.resource.JsonDataLoader;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.world.waypoint.WaypointStyle;
import net.minecraft.world.waypoint.WaypointStyles;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class WaypointStyleAssetManager extends JsonDataLoader<WaypointStyleAsset> {
	private static ResourceFinder FINDER;
	private static WaypointStyleAsset MISSING;
	private Map<RegistryKey<WaypointStyle>, WaypointStyleAsset> registry;
	public WaypointStyleAssetManager() { throw new UnsupportedOperationException(); }
	protected void apply(Map<Identifier, WaypointStyleAsset> map, ResourceManager resourceManager, Profiler profiler) { throw new UnsupportedOperationException(); }
	public WaypointStyleAsset get(RegistryKey<WaypointStyle> key) { throw new UnsupportedOperationException(); }
}
