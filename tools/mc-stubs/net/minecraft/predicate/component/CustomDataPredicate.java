package net.minecraft.predicate.component;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.predicate.NbtPredicate;

public record CustomDataPredicate(NbtPredicate value) implements ComponentPredicate {
	public static Codec<CustomDataPredicate> CODEC;
	public boolean test(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public static CustomDataPredicate customData(NbtPredicate value) { throw new UnsupportedOperationException(); }
}
