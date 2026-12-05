package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import net.minecraft.obfuscate.DontObfuscate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.Structure;

public class StructureGenerationEvent extends Event {
	public static String EVENT_NAME;
	public static EventType TYPE;
	public int chunkPosX;
	public int chunkPosZ;
	public String structure;
	public String level;
	public boolean success;
	public StructureGenerationEvent(ChunkPos chunkPos, RegistryEntry<Structure> structure, RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
	public interface Names {
		public static final String CHUNK_POS_X = null;
		public static final String CHUNK_POS_Z = null;
		public static final String STRUCTURE = null;
		public static final String LEVEL = null;
		public static final String SUCCESS = null;
	}
	public StructureGenerationEvent() {}
}
