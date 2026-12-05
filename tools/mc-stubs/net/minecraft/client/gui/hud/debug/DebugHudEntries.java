package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;

public class DebugHudEntries {
	private static Map<Identifier, DebugHudEntry> ENTRIES;
	public static Identifier GAME_VERSION;
	public static Identifier FPS;
	public static Identifier TPS;
	public static Identifier MEMORY;
	public static Identifier SYSTEM_SPECS;
	public static Identifier LOOKING_AT_BLOCK;
	public static Identifier LOOKING_AT_FLUID;
	public static Identifier LOOKING_AT_ENTITY;
	public static Identifier CHUNK_RENDER_STATS;
	public static Identifier CHUNK_GENERATION_STATS;
	public static Identifier ENTITY_RENDER_STATS;
	public static Identifier PARTICLE_RENDER_STATS;
	public static Identifier CHUNK_SOURCE_STATS;
	public static Identifier PLAYER_POSITION;
	public static Identifier PLAYER_SECTION_POSITION;
	public static Identifier LIGHT_LEVELS;
	public static Identifier HEIGHTMAP;
	public static Identifier BIOME;
	public static Identifier LOCAL_DIFFICULTY;
	public static Identifier ENTITY_SPAWN_COUNTS;
	public static Identifier SOUND_MOOD;
	public static Identifier POST_EFFECT;
	public static Identifier ENTITY_HITBOXES;
	public static Identifier CHUNK_BORDERS;
	public static Identifier THREE_DIMENSIONAL_CROSSHAIR;
	public static Identifier CHUNK_SECTION_PATHS;
	public static Identifier GPU_UTILIZATION;
	public static Identifier SIMPLE_PERFORMANCE_IMPACTORS;
	public static Identifier CHUNK_SECTION_OCTREE;
	public static Identifier VISUALIZE_WATER_LEVELS;
	public static Identifier VISUALIZE_HEIGHTMAP;
	public static Identifier VISUALIZE_COLLISION_BOXES;
	public static Identifier VISUALIZE_ENTITY_SUPPORTING_BLOCKS;
	public static Identifier VISUALIZE_BLOCK_LIGHT_LEVELS;
	public static Identifier VISUALIZE_SKY_LIGHT_LEVELS;
	public static Identifier VISUALIZE_SOLID_FACES;
	public static Identifier VISUALIZE_CHUNKS_ON_SERVER;
	public static Identifier VISUALIZE_SKY_LIGHT_SECTIONS;
	public static Identifier CHUNK_SECTION_VISIBILITY;
	public static Map<DebugProfileType, Map<Identifier, DebugHudEntryVisibility>> PROFILES;
	private static Identifier registerVanilla(String id, DebugHudEntry entry) { throw new UnsupportedOperationException(); }
	public static Identifier register(Identifier id, DebugHudEntry entry) { throw new UnsupportedOperationException(); }
	public static Map<Identifier, DebugHudEntry> getEntries() { throw new UnsupportedOperationException(); }
	public static DebugHudEntry get(Identifier id) { throw new UnsupportedOperationException(); }
}
