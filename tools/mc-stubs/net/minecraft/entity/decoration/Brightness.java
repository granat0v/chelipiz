package net.minecraft.entity.decoration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.dynamic.Codecs;

public record Brightness(int block, int sky) {
	public static Codec<Integer> LIGHT_LEVEL_CODEC;
	public static Codec<Brightness> CODEC;
	public static Brightness FULL;
	public static int pack(int block, int sky) { throw new UnsupportedOperationException(); }
	public int pack() { throw new UnsupportedOperationException(); }
	public static int unpackBlock(int packed) { throw new UnsupportedOperationException(); }
	public static int unpackSky(int packed) { throw new UnsupportedOperationException(); }
	public static Brightness unpack(int packed) { throw new UnsupportedOperationException(); }
}
