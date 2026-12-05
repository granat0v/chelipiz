package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.collection.CollectionPredicate;
import net.minecraft.predicate.component.ComponentSubPredicate;
import java.util.Optional;

public record FireworksPredicate(Optional<CollectionPredicate<FireworkExplosionComponent, FireworkExplosionPredicate.Predicate>> explosions, NumberRange.IntRange flightDuration) implements ComponentSubPredicate<FireworksComponent> {
	public static Codec<FireworksPredicate> CODEC;
	public ComponentType<FireworksComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(FireworksComponent component) { throw new UnsupportedOperationException(); }
}
