package net.minecraft.item.map;

import net.minecraft.block.MapColor;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class MapDecorationTypes {
	private static int TRIAL_CHAMBERS_MAP_COLOR;
	public static RegistryEntry<MapDecorationType> PLAYER;
	public static RegistryEntry<MapDecorationType> FRAME;
	public static RegistryEntry<MapDecorationType> RED_MARKER;
	public static RegistryEntry<MapDecorationType> BLUE_MARKER;
	public static RegistryEntry<MapDecorationType> TARGET_X;
	public static RegistryEntry<MapDecorationType> TARGET_POINT;
	public static RegistryEntry<MapDecorationType> PLAYER_OFF_MAP;
	public static RegistryEntry<MapDecorationType> PLAYER_OFF_LIMITS;
	public static RegistryEntry<MapDecorationType> MANSION;
	public static RegistryEntry<MapDecorationType> MONUMENT;
	public static RegistryEntry<MapDecorationType> BANNER_WHITE;
	public static RegistryEntry<MapDecorationType> BANNER_ORANGE;
	public static RegistryEntry<MapDecorationType> BANNER_MAGENTA;
	public static RegistryEntry<MapDecorationType> BANNER_LIGHT_BLUE;
	public static RegistryEntry<MapDecorationType> BANNER_YELLOW;
	public static RegistryEntry<MapDecorationType> BANNER_LIME;
	public static RegistryEntry<MapDecorationType> BANNER_PINK;
	public static RegistryEntry<MapDecorationType> BANNER_GRAY;
	public static RegistryEntry<MapDecorationType> BANNER_LIGHT_GRAY;
	public static RegistryEntry<MapDecorationType> BANNER_CYAN;
	public static RegistryEntry<MapDecorationType> BANNER_PURPLE;
	public static RegistryEntry<MapDecorationType> BANNER_BLUE;
	public static RegistryEntry<MapDecorationType> BANNER_BROWN;
	public static RegistryEntry<MapDecorationType> BANNER_GREEN;
	public static RegistryEntry<MapDecorationType> BANNER_RED;
	public static RegistryEntry<MapDecorationType> BANNER_BLACK;
	public static RegistryEntry<MapDecorationType> RED_X;
	public static RegistryEntry<MapDecorationType> VILLAGE_DESERT;
	public static RegistryEntry<MapDecorationType> VILLAGE_PLAINS;
	public static RegistryEntry<MapDecorationType> VILLAGE_SAVANNA;
	public static RegistryEntry<MapDecorationType> VILLAGE_SNOWY;
	public static RegistryEntry<MapDecorationType> VILLAGE_TAIGA;
	public static RegistryEntry<MapDecorationType> JUNGLE_TEMPLE;
	public static RegistryEntry<MapDecorationType> SWAMP_HUT;
	public static RegistryEntry<MapDecorationType> TRIAL_CHAMBERS;
	public static RegistryEntry<MapDecorationType> getDefault(Registry<MapDecorationType> registry) { throw new UnsupportedOperationException(); }
	private static RegistryEntry<MapDecorationType> register(String id, String assetId, boolean showOnItemFrame, boolean trackCount) { throw new UnsupportedOperationException(); }
	private static RegistryEntry<MapDecorationType> register(String id, String assetId, boolean showOnItemFrame, int mapColor, boolean trackCount, boolean explorationMapElement) { throw new UnsupportedOperationException(); }
}
