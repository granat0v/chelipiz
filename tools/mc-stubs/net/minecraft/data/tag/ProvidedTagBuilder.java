package net.minecraft.data.tag;

import net.fabricmc.fabric.api.datagen.v1.provider.FabricProvidedTagBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagBuilder;
import net.minecraft.registry.tag.TagKey;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;
import java.util.stream.Stream;

public interface ProvidedTagBuilder<E, T> extends FabricProvidedTagBuilder<E, T> {
	ProvidedTagBuilder<E, T> add(E value);
	default ProvidedTagBuilder<E, T> add(E... values) { throw new UnsupportedOperationException(); }
	default ProvidedTagBuilder<E, T> add(Collection<E> values) { throw new UnsupportedOperationException(); }
	default ProvidedTagBuilder<E, T> add(Stream<E> values) { throw new UnsupportedOperationException(); }
	ProvidedTagBuilder<E, T> addOptional(E value);
	ProvidedTagBuilder<E, T> addTag(TagKey<T> tag);
	ProvidedTagBuilder<E, T> addOptionalTag(TagKey<T> tag);
	static <T>ProvidedTagBuilder<RegistryKey<T>, T> of(TagBuilder builder) { throw new UnsupportedOperationException(); }
	default <U>ProvidedTagBuilder<U, T> mapped(Function<U, E> mapper) { throw new UnsupportedOperationException(); }
}
