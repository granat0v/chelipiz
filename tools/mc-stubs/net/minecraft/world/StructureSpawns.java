package net.minecraft.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.collection.Pool;
import net.minecraft.world.biome.SpawnSettings;

public record StructureSpawns(StructureSpawns.BoundingBox boundingBox, Pool<SpawnSettings.SpawnEntry> spawns) {
	public static Codec<StructureSpawns> CODEC;
	public static enum BoundingBox implements StringIdentifiable {
		PIECE, STRUCTURE;
		BoundingBox() {}
		public static Codec<StructureSpawns.BoundingBox> CODEC;
		private String name;
		BoundingBox(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
