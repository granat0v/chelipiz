package net.minecraft.util.dynamic;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.NbtElement;

public class CodecCache {
	public LoadingCache<Key<?, ?>, DataResult<?>> cache;
	public CodecCache(int size) { throw new UnsupportedOperationException(); }
	public <A>Codec<A> wrap(Codec<A> codec) { throw new UnsupportedOperationException(); }
	record Key<A, T>(Codec<A> codec, A value, DynamicOps<T> ops) {
		DataResult<T> encode() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
	}
	public CodecCache() {}
}
