package net.minecraft.world.chunk;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.collection.EmptyPaletteStorage;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.collection.PackedIntegerArray;
import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.thread.LockHelper;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.LongStream;

public class PalettedContainer<T> implements PaletteResizeListener<T>, ReadableContainer<T> {
	private static int INITIAL_BITS;
	private PalettedContainer.Data<T> data;
	private PaletteProvider<T> paletteProvider;
	private LockHelper lockHelper;
	public void lock() { throw new UnsupportedOperationException(); }
	public void unlock() { throw new UnsupportedOperationException(); }
	public static <T>Codec<PalettedContainer<T>> createPalettedContainerCodec(Codec<T> entryCodec, PaletteProvider<T> provider, T defaultValue) { throw new UnsupportedOperationException(); }
	public static <T>Codec<ReadableContainer<T>> createReadableContainerCodec(Codec<T> entryCodec, PaletteProvider<T> provider, T defaultValue) { throw new UnsupportedOperationException(); }
	private static <T, C extends ReadableContainer<T>>Codec<C> createCodec(Codec<T> entryCodec, PaletteProvider<T> provider, T defaultValue, ReadableContainer.Reader<T, C> reader) { throw new UnsupportedOperationException(); }
	public PalettedContainer(PaletteProvider<T> paletteProvider, PaletteType type, PaletteStorage storage, Palette<T> palette) { throw new UnsupportedOperationException(); }
	public PalettedContainer(PalettedContainer<T> container) { throw new UnsupportedOperationException(); }
	public PalettedContainer(T defaultValue, PaletteProvider<T> paletteProvider) { throw new UnsupportedOperationException(); }
	private PalettedContainer.Data<T> getCompatibleData(PalettedContainer.Data<T> previousData, int bits) { throw new UnsupportedOperationException(); }
	public int onResize(int newBits, T object) { throw new UnsupportedOperationException(); }
	public T swap(int x, int y, int z, T value) { throw new UnsupportedOperationException(); }
	public T swapUnsafe(int x, int y, int z, T value) { throw new UnsupportedOperationException(); }
	private T swap(int index, T value) { throw new UnsupportedOperationException(); }
	public void set(int x, int y, int z, T value) { throw new UnsupportedOperationException(); }
	private void set(int index, T value) { throw new UnsupportedOperationException(); }
	public T get(int x, int y, int z) { throw new UnsupportedOperationException(); }
	protected T get(int index) { throw new UnsupportedOperationException(); }
	public void forEachValue(Consumer<T> action) { throw new UnsupportedOperationException(); }
	public void readPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public void writePacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static <T>DataResult<PalettedContainer<T>> read(PaletteProvider<T> provider, ReadableContainer.Serialized<T> serialized) { throw new UnsupportedOperationException(); }
	public ReadableContainer.Serialized<T> serialize(PaletteProvider<T> provider) { throw new UnsupportedOperationException(); }
	private static <T>int[] repack(PaletteStorage storage, Palette<T> oldPalette, Palette<T> newPalette) { throw new UnsupportedOperationException(); }
	public int getPacketSize() { throw new UnsupportedOperationException(); }
	public int getElementBits() { throw new UnsupportedOperationException(); }
	public boolean hasAny(Predicate<T> predicate) { throw new UnsupportedOperationException(); }
	public PalettedContainer<T> copy() { throw new UnsupportedOperationException(); }
	public PalettedContainer<T> slice() { throw new UnsupportedOperationException(); }
	public void count(PalettedContainer.Counter<T> counter) { throw new UnsupportedOperationException(); }
	public interface Counter<T> {
		void accept(T object, int count);
	}
	record Data<T>(PaletteType configuration, PaletteStorage storage, Palette<T> palette) {
		public void importFrom(Palette<T> sourcePalette, PaletteStorage sourceStorage) { throw new UnsupportedOperationException(); }
		public int getPacketSize(IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
		public void writePacket(PacketByteBuf buf, IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
		public PalettedContainer.Data<T> copy() { throw new UnsupportedOperationException(); }
	}
	public PalettedContainer() {}
}
