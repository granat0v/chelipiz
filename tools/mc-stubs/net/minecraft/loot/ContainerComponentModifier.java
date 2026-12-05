package net.minecraft.loot;

import net.minecraft.component.ComponentType;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.slot.ItemStream;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public interface ContainerComponentModifier<T> {
	ComponentType<T> getComponentType();
	T getDefault();
	T apply(T component, Stream<ItemStack> contents);
	Stream<ItemStack> stream(T component);
	default void apply(ItemStack stack, T component, Stream<ItemStack> contents) { throw new UnsupportedOperationException(); }
	default void apply(ItemStack stack, Stream<ItemStack> contents) { throw new UnsupportedOperationException(); }
	default void apply(ItemStack stack, UnaryOperator<ItemStack> contentsOperator) { throw new UnsupportedOperationException(); }
	default ItemStream stream(ItemStack stack) { throw new UnsupportedOperationException(); }
}
