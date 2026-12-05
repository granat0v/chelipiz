package net.minecraft.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.datafixer.DataFixTypes;

public class IdCountsState extends PersistentState {
	private static int UNSET_ID;
	public static Codec<IdCountsState> CODEC;
	public static PersistentStateType<IdCountsState> STATE_TYPE;
	private int map;
	public IdCountsState() { throw new UnsupportedOperationException(); }
	public IdCountsState(int map) { throw new UnsupportedOperationException(); }
	public MapIdComponent createNextMapId() { throw new UnsupportedOperationException(); }
}
