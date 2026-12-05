package net.minecraft.world.level;

import net.minecraft.server.MinecraftServer;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.world.GameMode;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.MutableWorldProperties;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.timer.Timer;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

public interface ServerWorldProperties extends MutableWorldProperties {
	String getLevelName();
	void setThundering(boolean thundering);
	int getRainTime();
	void setRainTime(int rainTime);
	void setThunderTime(int thunderTime);
	int getThunderTime();
	default void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) { throw new UnsupportedOperationException(); }
	int getClearWeatherTime();
	void setClearWeatherTime(int clearWeatherTime);
	int getWanderingTraderSpawnDelay();
	void setWanderingTraderSpawnDelay(int wanderingTraderSpawnDelay);
	int getWanderingTraderSpawnChance();
	void setWanderingTraderSpawnChance(int wanderingTraderSpawnChance);
	UUID getWanderingTraderId();
	void setWanderingTraderId(UUID wanderingTraderId);
	GameMode getGameMode();
	Optional<WorldBorder.Properties> getWorldBorder();
	void setWorldBorder(Optional<WorldBorder.Properties> worldBorder);
	boolean isInitialized();
	void setInitialized(boolean initialized);
	boolean areCommandsAllowed();
	void setGameMode(GameMode gameMode);
	Timer<MinecraftServer> getScheduledEvents();
	void setTime(long time);
	void setTimeOfDay(long timeOfDay);
	GameRules getGameRules();
}
