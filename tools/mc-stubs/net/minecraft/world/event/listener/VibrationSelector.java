package net.minecraft.world.event.listener;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.event.Vibrations;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Optional;

public class VibrationSelector {
	public static Codec<VibrationSelector> CODEC;
	private Optional<Pair<Vibration, Long>> current;
	public VibrationSelector(Optional<Vibration> vibration, long tick) { throw new UnsupportedOperationException(); }
	public VibrationSelector() { throw new UnsupportedOperationException(); }
	public void tryAccept(Vibration vibration, long tick) { throw new UnsupportedOperationException(); }
	public Optional<Vibration> getVibrationToTick(long currentTick) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	private boolean shouldSelect(Vibration candidate, long tick) { throw new UnsupportedOperationException(); }
}
