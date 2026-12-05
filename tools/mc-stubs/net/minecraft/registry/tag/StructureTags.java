package net.minecraft.registry.tag;

import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.structure.Structure;

public interface StructureTags {
	public static final TagKey<Structure> EYE_OF_ENDER_LOCATED = null;
	public static final TagKey<Structure> DOLPHIN_LOCATED = null;
	public static final TagKey<Structure> ON_WOODLAND_EXPLORER_MAPS = null;
	public static final TagKey<Structure> ON_OCEAN_EXPLORER_MAPS = null;
	public static final TagKey<Structure> ON_SAVANNA_VILLAGE_MAPS = null;
	public static final TagKey<Structure> ON_DESERT_VILLAGE_MAPS = null;
	public static final TagKey<Structure> ON_PLAINS_VILLAGE_MAPS = null;
	public static final TagKey<Structure> ON_TAIGA_VILLAGE_MAPS = null;
	public static final TagKey<Structure> ON_SNOWY_VILLAGE_MAPS = null;
	public static final TagKey<Structure> ON_JUNGLE_EXPLORER_MAPS = null;
	public static final TagKey<Structure> ON_SWAMP_EXPLORER_MAPS = null;
	public static final TagKey<Structure> ON_TREASURE_MAPS = null;
	public static final TagKey<Structure> ON_TRIAL_CHAMBERS_MAPS = null;
	public static final TagKey<Structure> CATS_SPAWN_IN = null;
	public static final TagKey<Structure> CATS_SPAWN_AS_BLACK = null;
	public static final TagKey<Structure> VILLAGE = null;
	public static final TagKey<Structure> MINESHAFT = null;
	public static final TagKey<Structure> SHIPWRECK = null;
	public static final TagKey<Structure> RUINED_PORTAL = null;
	public static final TagKey<Structure> OCEAN_RUIN = null;
	private static TagKey<Structure> of(String id) { throw new UnsupportedOperationException(); }
}
