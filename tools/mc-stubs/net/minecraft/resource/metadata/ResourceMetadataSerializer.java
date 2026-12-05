package net.minecraft.resource.metadata;

import com.mojang.serialization.Codec;
import java.util.Optional;

public record ResourceMetadataSerializer<T>(String name, Codec<T> codec) {
	public Value<T> value(T value) { throw new UnsupportedOperationException(); }
	public record Value<T>(ResourceMetadataSerializer<T> type, T value) {
		public <U>Optional<U> getValueIfMatching(ResourceMetadataSerializer<U> serializer) { throw new UnsupportedOperationException(); }
	}
}
