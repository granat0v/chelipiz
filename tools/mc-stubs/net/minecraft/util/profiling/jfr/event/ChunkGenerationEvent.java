package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import net.minecraft.obfuscate.DontObfuscate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;

public class ChunkGenerationEvent extends Event {
	public static String EVENT_NAME;
	public static EventType TYPE;
	public int worldPosX;
	public int worldPosZ;
	public int chunkPosX;
	public int chunkPosZ;
	public String targetStatus;
	public String level;
	public ChunkGenerationEvent(ChunkPos chunkPos, RegistryKey<World> world, String targetStatus) { throw new UnsupportedOperationException(); }
	public static class Names {
		public static String WORLD_POS_X;
		public static String WORLD_POS_Z;
		public static String CHUNK_POS_X;
		public static String CHUNK_POS_Z;
		public static String STATUS;
		public static String LEVEL;
		public Names() { throw new UnsupportedOperationException(); }
	}
	public ChunkGenerationEvent() {}
}
