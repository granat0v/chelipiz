package net.minecraft.client.gl;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public record Defines(Map<String, String> values, Set<String> flags) {
	public static Defines EMPTY;
	public static Codec<Defines> CODEC;
	public static Defines.Builder builder() { throw new UnsupportedOperationException(); }
	public Defines withMerged(Defines other) { throw new UnsupportedOperationException(); }
	public String toSource() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableMap.Builder<String, String> values;
		private ImmutableSet.Builder<String> flags;
		public Builder() { throw new UnsupportedOperationException(); }
		public Defines.Builder define(String key, String value) { throw new UnsupportedOperationException(); }
		public Defines.Builder define(String key, float value) { throw new UnsupportedOperationException(); }
		public Defines.Builder define(String key, int value) { throw new UnsupportedOperationException(); }
		public Defines.Builder flag(String flag) { throw new UnsupportedOperationException(); }
		public Defines build() { throw new UnsupportedOperationException(); }
		private static String escapeLinebreak(String value) { throw new UnsupportedOperationException(); }
	}
}
