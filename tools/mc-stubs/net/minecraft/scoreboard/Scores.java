package net.minecraft.scoreboard;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.Map;
import java.util.function.Consumer;

class Scores {
	private Reference2ObjectOpenHashMap<ScoreboardObjective, ScoreboardScore> scores;
	public ScoreboardScore get(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public ScoreboardScore getOrCreate(ScoreboardObjective objective, Consumer<ScoreboardScore> onCreate) { throw new UnsupportedOperationException(); }
	public boolean remove(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public boolean hasScores() { throw new UnsupportedOperationException(); }
	public Object2IntMap<ScoreboardObjective> getScoresAsIntMap() { throw new UnsupportedOperationException(); }
	void put(ScoreboardObjective objective, ScoreboardScore score) { throw new UnsupportedOperationException(); }
	Map<ScoreboardObjective, ScoreboardScore> getScores() { throw new UnsupportedOperationException(); }
}
