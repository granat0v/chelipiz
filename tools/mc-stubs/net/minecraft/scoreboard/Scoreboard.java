package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.text.Text;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.function.Consumer;

public class Scoreboard {
	public static String TEAM_SCORE_PREFIX;
	private static Logger LOGGER;
	private Object2ObjectMap<String, ScoreboardObjective> objectives;
	private Reference2ObjectMap<ScoreboardCriterion, List<ScoreboardObjective>> objectivesByCriterion;
	private Map<String, Scores> scores;
	private Map<ScoreboardDisplaySlot, ScoreboardObjective> objectiveSlots;
	private Object2ObjectMap<String, Team> teams;
	private Object2ObjectMap<String, Team> teamsByScoreHolder;
	public ScoreboardObjective getNullableObjective(String name) { throw new UnsupportedOperationException(); }
	public ScoreboardObjective addObjective(String name, ScoreboardCriterion criterion, Text displayName, ScoreboardCriterion.RenderType renderType, boolean displayAutoUpdate, NumberFormat numberFormat) { throw new UnsupportedOperationException(); }
	public final void forEachScore(ScoreboardCriterion criterion, ScoreHolder scoreHolder, Consumer<ScoreAccess> action) { throw new UnsupportedOperationException(); }
	private Scores getScores(String scoreHolderName) { throw new UnsupportedOperationException(); }
	public ScoreAccess getOrCreateScore(ScoreHolder scoreHolder, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public ScoreAccess getOrCreateScore(ScoreHolder scoreHolder, ScoreboardObjective objective, boolean forceWritable) { throw new UnsupportedOperationException(); }
	public ReadableScoreboardScore getScore(ScoreHolder scoreHolder, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public Collection<ScoreboardEntry> getScoreboardEntries(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public Collection<ScoreboardObjective> getObjectives() { throw new UnsupportedOperationException(); }
	public Collection<String> getObjectiveNames() { throw new UnsupportedOperationException(); }
	public Collection<ScoreHolder> getKnownScoreHolders() { throw new UnsupportedOperationException(); }
	public void removeScores(ScoreHolder scoreHolder) { throw new UnsupportedOperationException(); }
	public void removeScore(ScoreHolder scoreHolder, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public Object2IntMap<ScoreboardObjective> getScoreHolderObjectives(ScoreHolder scoreHolder) { throw new UnsupportedOperationException(); }
	public void removeObjective(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void setObjectiveSlot(ScoreboardDisplaySlot slot, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public ScoreboardObjective getObjectiveForSlot(ScoreboardDisplaySlot slot) { throw new UnsupportedOperationException(); }
	public Team getTeam(String name) { throw new UnsupportedOperationException(); }
	public Team addTeam(String name) { throw new UnsupportedOperationException(); }
	public void removeTeam(Team team) { throw new UnsupportedOperationException(); }
	public boolean addScoreHolderToTeam(String scoreHolderName, Team team) { throw new UnsupportedOperationException(); }
	public boolean clearTeam(String scoreHolderName) { throw new UnsupportedOperationException(); }
	public void removeScoreHolderFromTeam(String scoreHolderName, Team team) { throw new UnsupportedOperationException(); }
	public Collection<String> getTeamNames() { throw new UnsupportedOperationException(); }
	public Collection<Team> getTeams() { throw new UnsupportedOperationException(); }
	public Team getScoreHolderTeam(String scoreHolderName) { throw new UnsupportedOperationException(); }
	public void updateObjective(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void updateExistingObjective(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void updateRemovedObjective(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	protected void updateScore(ScoreHolder scoreHolder, ScoreboardObjective objective, ScoreboardScore score) { throw new UnsupportedOperationException(); }
	protected void resetScore(ScoreHolder scoreHolder, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void onScoreHolderRemoved(ScoreHolder scoreHolder) { throw new UnsupportedOperationException(); }
	public void onScoreRemoved(ScoreHolder scoreHolder, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void updateScoreboardTeamAndPlayers(Team team) { throw new UnsupportedOperationException(); }
	public void updateScoreboardTeam(Team team) { throw new UnsupportedOperationException(); }
	public void updateRemovedTeam(Team team) { throw new UnsupportedOperationException(); }
	public void clearDeadEntity(Entity entity) { throw new UnsupportedOperationException(); }
	protected List<PackedEntry> pack() { throw new UnsupportedOperationException(); }
	protected void addEntry(PackedEntry packedEntry) { throw new UnsupportedOperationException(); }
	protected List<Team.Packed> getPackedTeams() { throw new UnsupportedOperationException(); }
	protected void addTeam(Team.Packed packedTeam) { throw new UnsupportedOperationException(); }
	protected List<ScoreboardObjective.Packed> getPackedObjectives() { throw new UnsupportedOperationException(); }
	protected void addObjective(ScoreboardObjective.Packed packedObjective) { throw new UnsupportedOperationException(); }
	protected Map<ScoreboardDisplaySlot, String> getObjectivesBySlots() { throw new UnsupportedOperationException(); }
	public record PackedEntry(String owner, String objective, ScoreboardScore.Packed score) {
		public static Codec<PackedEntry> CODEC;
	}
}
