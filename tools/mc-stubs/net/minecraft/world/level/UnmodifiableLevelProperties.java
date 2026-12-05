package net.minecraft.world.level;

import net.minecraft.server.MinecraftServer;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.world.*;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.timer.Timer;
import java.util.Optional;
import java.util.UUID;

public class UnmodifiableLevelProperties implements ServerWorldProperties {
	private SaveProperties saveProperties;
	private ServerWorldProperties worldProperties;
	public UnmodifiableLevelProperties(SaveProperties saveProperties, ServerWorldProperties worldProperties) { throw new UnsupportedOperationException(); }
	public WorldProperties.SpawnPoint getSpawnPoint() { throw new UnsupportedOperationException(); }
	public long getTime() { throw new UnsupportedOperationException(); }
	public long getTimeOfDay() { throw new UnsupportedOperationException(); }
	public String getLevelName() { throw new UnsupportedOperationException(); }
	public int getClearWeatherTime() { throw new UnsupportedOperationException(); }
	public void setClearWeatherTime(int clearWeatherTime) { throw new UnsupportedOperationException(); }
	public boolean isThundering() { throw new UnsupportedOperationException(); }
	public int getThunderTime() { throw new UnsupportedOperationException(); }
	public boolean isRaining() { throw new UnsupportedOperationException(); }
	public int getRainTime() { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public void setTime(long time) { throw new UnsupportedOperationException(); }
	public void setTimeOfDay(long timeOfDay) { throw new UnsupportedOperationException(); }
	public void setSpawnPoint(WorldProperties.SpawnPoint spawnPoint) { throw new UnsupportedOperationException(); }
	public void setThundering(boolean thundering) { throw new UnsupportedOperationException(); }
	public void setThunderTime(int thunderTime) { throw new UnsupportedOperationException(); }
	public void setRaining(boolean raining) { throw new UnsupportedOperationException(); }
	public void setRainTime(int rainTime) { throw new UnsupportedOperationException(); }
	public void setGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	public boolean areCommandsAllowed() { throw new UnsupportedOperationException(); }
	public boolean isInitialized() { throw new UnsupportedOperationException(); }
	public void setInitialized(boolean initialized) { throw new UnsupportedOperationException(); }
	public GameRules getGameRules() { throw new UnsupportedOperationException(); }
	public Optional<WorldBorder.Properties> getWorldBorder() { throw new UnsupportedOperationException(); }
	public void setWorldBorder(Optional<WorldBorder.Properties> worldBorder) { throw new UnsupportedOperationException(); }
	public Difficulty getDifficulty() { throw new UnsupportedOperationException(); }
	public boolean isDifficultyLocked() { throw new UnsupportedOperationException(); }
	public Timer<MinecraftServer> getScheduledEvents() { throw new UnsupportedOperationException(); }
	public int getWanderingTraderSpawnDelay() { throw new UnsupportedOperationException(); }
	public void setWanderingTraderSpawnDelay(int wanderingTraderSpawnDelay) { throw new UnsupportedOperationException(); }
	public int getWanderingTraderSpawnChance() { throw new UnsupportedOperationException(); }
	public void setWanderingTraderSpawnChance(int wanderingTraderSpawnChance) { throw new UnsupportedOperationException(); }
	public UUID getWanderingTraderId() { throw new UnsupportedOperationException(); }
	public void setWanderingTraderId(UUID wanderingTraderId) { throw new UnsupportedOperationException(); }
	public void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) { throw new UnsupportedOperationException(); }
	public UnmodifiableLevelProperties() {}
}
