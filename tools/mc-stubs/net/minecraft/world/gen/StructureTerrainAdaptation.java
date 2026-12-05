package net.minecraft.world.gen;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum StructureTerrainAdaptation implements StringIdentifiable {
	NONE, BURY, BEARD_THIN, BEARD_BOX, ENCAPSULATE;
	StructureTerrainAdaptation() {}
	public static Codec<StructureTerrainAdaptation> CODEC;
	private String name;
	StructureTerrainAdaptation(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
