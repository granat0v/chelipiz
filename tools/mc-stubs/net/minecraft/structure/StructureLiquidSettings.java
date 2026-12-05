package net.minecraft.structure;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum StructureLiquidSettings implements StringIdentifiable {
	IGNORE_WATERLOGGING, APPLY_WATERLOGGING;
	StructureLiquidSettings() {}
	public static Codec<StructureLiquidSettings> codec;
	private String id;
	StructureLiquidSettings(String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
