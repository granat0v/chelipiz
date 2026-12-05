package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.predicate.component.ComponentSubPredicate;
import java.util.Optional;

public record FireworkExplosionPredicate(FireworkExplosionPredicate.Predicate predicate) implements ComponentSubPredicate<FireworkExplosionComponent> {
	public static Codec<FireworkExplosionPredicate> CODEC;
	public ComponentType<FireworkExplosionComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(FireworkExplosionComponent component) { throw new UnsupportedOperationException(); }
	public record Predicate(Optional<FireworkExplosionComponent.Type> shape, Optional<Boolean> twinkle, Optional<Boolean> trail) implements java.util.function.Predicate<FireworkExplosionComponent> {
		public static Codec<FireworkExplosionPredicate.Predicate> CODEC;
		public boolean test(FireworkExplosionComponent component) { throw new UnsupportedOperationException(); }
	}
}
