package net.minecraft.util;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import java.util.function.Function;

public enum TriState implements StringIdentifiable {
	TRUE, FALSE, DEFAULT;
	TriState() {}
	public static Codec<TriState> CODEC;
	private String name;
	TriState(String name) { throw new UnsupportedOperationException(); }
	public static TriState ofBoolean(boolean value) { throw new UnsupportedOperationException(); }
	public boolean asBoolean(boolean fallback) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
