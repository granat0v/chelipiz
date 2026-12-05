package net.minecraft.world.chunk;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.collection.IndexedIterable;
import java.util.function.Predicate;

public class IdListPalette<T> implements Palette<T> {
	private IndexedIterable<T> idList;
	public IdListPalette(IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public int index(T object, PaletteResizeListener<T> listener) { throw new UnsupportedOperationException(); }
	public boolean hasAny(Predicate<T> predicate) { throw new UnsupportedOperationException(); }
	public T get(int id) { throw new UnsupportedOperationException(); }
	public void readPacket(PacketByteBuf buf, IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public void writePacket(PacketByteBuf buf, IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public int getPacketSize(IndexedIterable<T> idList) { throw new UnsupportedOperationException(); }
	public int getSize() { throw new UnsupportedOperationException(); }
	public Palette<T> copy() { throw new UnsupportedOperationException(); }
	public IdListPalette() {}
}
