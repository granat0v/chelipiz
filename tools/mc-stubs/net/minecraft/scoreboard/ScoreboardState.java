package net.minecraft.scoreboard;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import java.util.List;
import java.util.Map;

public class ScoreboardState extends PersistentState {
	public static PersistentStateType<ScoreboardState> TYPE;
	private Packed packedState;
	public ScoreboardState() { throw new UnsupportedOperationException(); }
	public ScoreboardState(Packed packedState) { throw new UnsupportedOperationException(); }
	public Packed getPackedState() { throw new UnsupportedOperationException(); }
	public void set(Packed packed) { throw new UnsupportedOperationException(); }
	public record Packed(List<ScoreboardObjective.Packed> objectives, List<Scoreboard.PackedEntry> scores, Map<ScoreboardDisplaySlot, String> displaySlots, List<Team.Packed> teams) {
		public static Packed EMPTY;
		public static Codec<Packed> CODEC;
	}
}
