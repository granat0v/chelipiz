package net.minecraft.world.chunk;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.encoding.VarInts;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.collection.Int2ObjectBiMap;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class BiMapPalette<T> implements Palette<T> {
	private Int2ObjectBiMap<T> map;
	private int indexBits;
	public BiMapPalette(int indexBits, List<T> values) { throw new UnsupportedOperationException(); }
	public BiMapPalette(int indexBits) { throw new UnsupportedOperationException(); }
	public BiMapPalette(int indexBits, Int2ObjectBiMap<T> map) { throw new UnsupportedOperationException(); }
	public static <A>Palette<A> create(int bits, List<A> values) { throw new UnsupportedOperationException(); }
	public int index(T object, PaletteResizeListener<T> listener) { throw new UnsupportedOperationException(); }
	public boolean hasAny(Predicate<T> predicate) { throw new UnsupportedOperationException(); }
	public T get(int id) { throw new UnsupportedOperationException(); }
	public void readPacket(PacketByteBuf buf, IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public void writePacket(PacketByteBuf buf, IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public int getPacketSize(IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public List<T> getElements() { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	public Palette<T> copy() { throw new UnsupportedOperationException(); }
	public BiMapPalette() {}
}
