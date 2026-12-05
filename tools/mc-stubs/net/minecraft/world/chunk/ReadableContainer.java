package net.minecraft.world.chunk;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.DataResult;
import net.minecraft.network.PacketByteBuf;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.LongStream;

public interface ReadableContainer<T> {
	T get(int x, int y, int z);
	void forEachValue(Consumer<T> action);
	void writePacket(PacketByteBuf buf);
	int getPacketSize();
	int getElementBits();
	boolean hasAny(Predicate<T> predicate);
	void count(PalettedContainer.Counter<T> counter);
	PalettedContainer<T> copy();
	PalettedContainer<T> slice();
	ReadableContainer.Serialized<T> serialize(PaletteProvider<T> provider);
	interface Reader<T, C> {
		DataResult<C> read(PaletteProvider<T> provider, ReadableContainer.Serialized<T> serialized);
	}
	record Serialized<T>(List<T> paletteEntries, Optional<LongStream> storage, int bitsPerEntry) {
		public static int MISSING_BITS_PER_ENTRY;
	}
}
