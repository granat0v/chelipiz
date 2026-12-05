package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.collection.CollectionPredicate;
import net.minecraft.predicate.component.ComponentSubPredicate;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import java.util.Optional;
import java.util.function.Predicate;

public record WrittenBookContentPredicate(Optional<CollectionPredicate<RawFilteredPair<Text>, WrittenBookContentPredicate.RawTextPredicate>> pages, Optional<String> author, Optional<String> title, NumberRange.IntRange generation, Optional<Boolean> resolved) implements ComponentSubPredicate<WrittenBookContentComponent> {
	public static Codec<WrittenBookContentPredicate> CODEC;
	public ComponentType<WrittenBookContentComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(WrittenBookContentComponent component) { throw new UnsupportedOperationException(); }
	public record RawTextPredicate(Text contents) implements Predicate<RawFilteredPair<Text>> {
		public static Codec<WrittenBookContentPredicate.RawTextPredicate> CODEC;
		public boolean test(RawFilteredPair<Text> page) { throw new UnsupportedOperationException(); }
	}
}
