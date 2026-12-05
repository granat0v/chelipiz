package net.minecraft.registry.tag;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class TagEntry {
	private static Codec<TagEntry> ENTRY_CODEC;
	public static Codec<TagEntry> CODEC;
	private Identifier id;
	private boolean tag;
	private boolean required;
	public TagEntry(Identifier id, boolean tag, boolean required) { throw new UnsupportedOperationException(); }
	public TagEntry(Codecs.TagEntryId id, boolean required) { throw new UnsupportedOperationException(); }
	private Codecs.TagEntryId getIdForCodec() { throw new UnsupportedOperationException(); }
	public static TagEntry create(Identifier id) { throw new UnsupportedOperationException(); }
	public static TagEntry createOptional(Identifier id) { throw new UnsupportedOperationException(); }
	public static TagEntry createTag(Identifier id) { throw new UnsupportedOperationException(); }
	public static TagEntry createOptionalTag(Identifier id) { throw new UnsupportedOperationException(); }
	public <T>boolean resolve(TagEntry.ValueGetter<T> valueGetter, Consumer<T> idConsumer) { throw new UnsupportedOperationException(); }
	public void forEachRequiredTagId(Consumer<Identifier> idConsumer) { throw new UnsupportedOperationException(); }
	public void forEachOptionalTagId(Consumer<Identifier> idConsumer) { throw new UnsupportedOperationException(); }
	public boolean canAdd(Predicate<Identifier> directEntryPredicate, Predicate<Identifier> tagEntryPredicate) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public interface ValueGetter<T> {
		T direct(Identifier id, boolean required);
		Collection<T> tag(Identifier id);
	}
	public TagEntry() {}
}
