package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class ServerScoreboard extends Scoreboard {
	private static int PACKET_MODE_ADD;
	private static int PACKET_MODE_REMOVE;
	private static int PACKET_MODE_UPDATE;
	private MinecraftServer server;
	private Set<ScoreboardObjective> syncableObjectives;
	private boolean dirty;
	public ServerScoreboard(MinecraftServer server) { throw new UnsupportedOperationException(); }
	public void read(ScoreboardState.Packed packed) { throw new UnsupportedOperationException(); }
	private ScoreboardState.Packed toPacked() { throw new UnsupportedOperationException(); }
	protected void updateScore(ScoreHolder scoreHolder, ScoreboardObjective objective, ScoreboardScore score) { throw new UnsupportedOperationException(); }
	protected void resetScore(ScoreHolder scoreHolder, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void onScoreHolderRemoved(ScoreHolder scoreHolder) { throw new UnsupportedOperationException(); }
	public void onScoreRemoved(ScoreHolder scoreHolder, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void setObjectiveSlot(ScoreboardDisplaySlot slot, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public boolean addScoreHolderToTeam(String scoreHolderName, Team team) { throw new UnsupportedOperationException(); }
	public void removeScoreHolderFromTeam(String scoreHolderName, Team team) { throw new UnsupportedOperationException(); }
	public void updateObjective(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void updateExistingObjective(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void updateRemovedObjective(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void updateScoreboardTeamAndPlayers(Team team) { throw new UnsupportedOperationException(); }
	public void updateScoreboardTeam(Team team) { throw new UnsupportedOperationException(); }
	public void updateRemovedTeam(Team team) { throw new UnsupportedOperationException(); }
	protected void markDirty() { throw new UnsupportedOperationException(); }
	public void writeTo(ScoreboardState state) { throw new UnsupportedOperationException(); }
	public List<Packet<?>> createChangePackets(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void startSyncing(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public List<Packet<?>> createRemovePackets(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public void stopSyncing(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	public int countDisplaySlots(ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	private void refreshWaypointTrackingFor(String playerName) { throw new UnsupportedOperationException(); }
	private void refreshWaypointTrackingFor(Team team) { throw new UnsupportedOperationException(); }
	public ServerScoreboard() {}
}
