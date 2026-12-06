package net.minecraft.registry;

import net.minecraft.util.Identifier;
public interface DefaultedRegistry<T> extends Registry<T> {
	Identifier getId(T value);
	T get(Identifier id);
	T get(int index);
	Identifier getDefaultId();
}
