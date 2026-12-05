package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.predicate.collection.CollectionPredicate;
import net.minecraft.predicate.component.ComponentSubPredicate;
import net.minecraft.text.RawFilteredPair;
import java.util.Optional;
import java.util.function.Predicate;

public record WritableBookContentPredicate(Optional<CollectionPredicate<RawFilteredPair<String>, WritableBookContentPredicate.RawStringPredicate>> pages) implements ComponentSubPredicate<WritableBookContentComponent> {
	public static Codec<WritableBookContentPredicate> CODEC;
	public ComponentType<WritableBookContentComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(WritableBookContentComponent component) { throw new UnsupportedOperationException(); }
	public record RawStringPredicate(String contents) implements Predicate<RawFilteredPair<String>> {
		public static Codec<WritableBookContentPredicate.RawStringPredicate> CODEC;
		public boolean test(RawFilteredPair<String> page) { throw new UnsupportedOperationException(); }
	}
}
