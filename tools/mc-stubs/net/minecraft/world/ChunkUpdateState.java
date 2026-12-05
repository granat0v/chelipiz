package net.minecraft.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.datafixer.DataFixTypes;

public class ChunkUpdateState extends PersistentState {
	private static Codec<LongSet> LONG_SET_CODEC;
	public static Codec<ChunkUpdateState> CODEC;
	private LongSet all;
	private LongSet remaining;
	public static PersistentStateType<ChunkUpdateState> createStateType(String id) { throw new UnsupportedOperationException(); }
	public ChunkUpdateState(LongSet all, LongSet remaining) { throw new UnsupportedOperationException(); }
	public ChunkUpdateState() { throw new UnsupportedOperationException(); }
	public void add(long pos) { throw new UnsupportedOperationException(); }
	public boolean contains(long pos) { throw new UnsupportedOperationException(); }
	public boolean isRemaining(long pos) { throw new UnsupportedOperationException(); }
	public void markResolved(long pos) { throw new UnsupportedOperationException(); }
	public LongSet getAll() { throw new UnsupportedOperationException(); }
}
