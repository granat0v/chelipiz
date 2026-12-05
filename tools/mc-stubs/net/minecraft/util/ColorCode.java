package net.minecraft.util;

import com.mojang.serialization.Codec;
import net.minecraft.util.dynamic.Codecs;
import java.util.HexFormat;

public record ColorCode(int rgba) {
	public static Codec<ColorCode> CODEC;
	public String toString() { throw new UnsupportedOperationException(); }
}
