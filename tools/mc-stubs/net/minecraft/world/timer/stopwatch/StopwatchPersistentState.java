package net.minecraft.world.timer.stopwatch;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.UnaryOperator;

public class StopwatchPersistentState extends PersistentState {
	private static Codec<StopwatchPersistentState> CODEC;
	public static PersistentStateType<StopwatchPersistentState> STATE_TYPE;
	private Map<Identifier, Stopwatch> stopwatches;
	public StopwatchPersistentState() { throw new UnsupportedOperationException(); }
	private static StopwatchPersistentState fromElapsedTimes(Map<Identifier, Long> elapsedTimes) { throw new UnsupportedOperationException(); }
	private Map<Identifier, Long> toElapsedTimes() { throw new UnsupportedOperationException(); }
	public Stopwatch get(Identifier id) { throw new UnsupportedOperationException(); }
	public boolean add(Identifier id, Stopwatch stopwatch) { throw new UnsupportedOperationException(); }
	public boolean update(Identifier id, UnaryOperator<Stopwatch> transform) { throw new UnsupportedOperationException(); }
	public boolean remove(Identifier id) { throw new UnsupportedOperationException(); }
	public boolean isDirty() { throw new UnsupportedOperationException(); }
	public List<Identifier> keys() { throw new UnsupportedOperationException(); }
	public static long getTimeMs() { throw new UnsupportedOperationException(); }
}
