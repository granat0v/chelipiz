package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.collection.CollectionPredicate;
import net.minecraft.predicate.component.ComponentSubPredicate;
import java.util.Optional;

public record ContainerPredicate(Optional<CollectionPredicate<ItemStack, ItemPredicate>> items) implements ComponentSubPredicate<ContainerComponent> {
	public static Codec<ContainerPredicate> CODEC;
	public ComponentType<ContainerComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(ContainerComponent component) { throw new UnsupportedOperationException(); }
}
