package net.minecraft.block.enums;

import com.mojang.serialization.Codec;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;

public enum StructureBlockMode implements StringIdentifiable {
	SAVE, LOAD, CORNER, DATA;
	StructureBlockMode() {}
	public static Codec<StructureBlockMode> CODEC;
	private String name;
	private Text text;
	StructureBlockMode(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public Text asText() { throw new UnsupportedOperationException(); }
}
