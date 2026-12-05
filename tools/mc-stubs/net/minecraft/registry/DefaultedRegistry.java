package net.minecraft.registry;

import net.minecraft.util.Identifier;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public interface DefaultedRegistry<T> extends Registry<T> {
	Identifier getId(T value);
	T get(Identifier id);
	T get(int index);
	Identifier getDefaultId();
}
