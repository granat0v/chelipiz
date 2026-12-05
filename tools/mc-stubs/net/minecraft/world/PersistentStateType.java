package net.minecraft.world;

import com.mojang.serialization.Codec;
import net.minecraft.datafixer.DataFixTypes;
import java.util.function.Supplier;

public record PersistentStateType<T>(String id, Supplier<T> constructor, Codec<T> codec, DataFixTypes dataFixType) {
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
