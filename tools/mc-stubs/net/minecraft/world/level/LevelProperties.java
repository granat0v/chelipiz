package net.minecraft.world.level;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import net.minecraft.SharedConstants;
import net.minecraft.entity.boss.dragon.EnderDragonFight;
import net.minecraft.nbt.*;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Util;
import net.minecraft.util.Uuids;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.world.*;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.level.storage.SaveVersionInfo;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.timer.Timer;
import net.minecraft.world.timer.TimerCallbackSerializer;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class LevelProperties implements ServerWorldProperties, SaveProperties {
	private static Logger LOGGER;
	public static String LEVEL_NAME_KEY;
	protected static String PLAYER_KEY;
	protected static String WORLD_GEN_SETTINGS_KEY;
	private static int ANVIL_FORMAT_VERSION;
	private LevelInfo levelInfo;
	private GeneratorOptions generatorOptions;
	private SpecialProperty specialProperty;
	private Lifecycle lifecycle;
	private WorldProperties.SpawnPoint spawnPoint;
	private long time;
	private long timeOfDay;
	private NbtCompound playerData;
	private int version;
	private int clearWeatherTime;
	private boolean raining;
	private int rainTime;
	private boolean thundering;
	private int thunderTime;
	private boolean initialized;
	private boolean difficultyLocked;
	private Optional<WorldBorder.Properties> worldBorder;
	private EnderDragonFight.Data dragonFight;
	private NbtCompound customBossEvents;
	private int wanderingTraderSpawnDelay;
	private int wanderingTraderSpawnChance;
	private UUID wanderingTraderId;
	private Set<String> serverBrands;
	private boolean modded;
	private Set<String> removedFeatures;
	private Timer<MinecraftServer> scheduledEvents;
	public LevelProperties(NbtCompound playerData, boolean modded, WorldProperties.SpawnPoint spawnPoint, long time, long timeOfDay, int version, int clearWeatherTime, int rainTime, boolean raining, int thunderTime, boolean thundering, boolean initialized, boolean difficultyLocked, Optional<WorldBorder.Properties> worldBorder, int wanderingTraderSpawnDelay, int wanderingTraderSpawnChance, UUID wanderingTraderId, Set<String> serverBrands, Set<String> removedFeatures, Timer<MinecraftServer> scheduledEvents, NbtCompound customBossEvents, EnderDragonFight.Data dragonFight, LevelInfo levelInfo, GeneratorOptions generatorOptions, SpecialProperty specialProperty, Lifecycle lifecycle) { throw new UnsupportedOperationException(); }
	public LevelProperties(LevelInfo levelInfo, GeneratorOptions generatorOptions, SpecialProperty specialProperty, Lifecycle lifecycle) { throw new UnsupportedOperationException(); }
	public static <T>LevelProperties readProperties(Dynamic<T> dynamic, LevelInfo info, SpecialProperty specialProperty, GeneratorOptions generatorOptions, Lifecycle lifecycle) { throw new UnsupportedOperationException(); }
	public NbtCompound cloneWorldNbt(DynamicRegistryManager registryManager, NbtCompound playerNbt) { throw new UnsupportedOperationException(); }
	private void updateProperties(DynamicRegistryManager registryManager, NbtCompound levelNbt, NbtCompound playerNbt) { throw new UnsupportedOperationException(); }
	private static NbtList createStringList(Set<String> strings) { throw new UnsupportedOperationException(); }
	public WorldProperties.SpawnPoint getSpawnPoint() { throw new UnsupportedOperationException(); }
	public long getTime() { throw new UnsupportedOperationException(); }
	public long getTimeOfDay() { throw new UnsupportedOperationException(); }
	public NbtCompound getPlayerData() { throw new UnsupportedOperationException(); }
	public void setTime(long time) { throw new UnsupportedOperationException(); }
	public void setTimeOfDay(long timeOfDay) { throw new UnsupportedOperationException(); }
	public void setSpawnPoint(WorldProperties.SpawnPoint spawnPoint) { throw new UnsupportedOperationException(); }
	public String getLevelName() { throw new UnsupportedOperationException(); }
	public int getVersion() { throw new UnsupportedOperationException(); }
	public int getClearWeatherTime() { throw new UnsupportedOperationException(); }
	public void setClearWeatherTime(int clearWeatherTime) { throw new UnsupportedOperationException(); }
	public boolean isThundering() { throw new UnsupportedOperationException(); }
	public void setThundering(boolean thundering) { throw new UnsupportedOperationException(); }
	public int getThunderTime() { throw new UnsupportedOperationException(); }
	public void setThunderTime(int thunderTime) { throw new UnsupportedOperationException(); }
	public boolean isRaining() { throw new UnsupportedOperationException(); }
	public void setRaining(boolean raining) { throw new UnsupportedOperationException(); }
	public int getRainTime() { throw new UnsupportedOperationException(); }
	public void setRainTime(int rainTime) { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public void setGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	public boolean areCommandsAllowed() { throw new UnsupportedOperationException(); }
	public boolean isInitialized() { throw new UnsupportedOperationException(); }
	public void setInitialized(boolean initialized) { throw new UnsupportedOperationException(); }
	public GameRules getGameRules() { throw new UnsupportedOperationException(); }
	public Optional<WorldBorder.Properties> getWorldBorder() { throw new UnsupportedOperationException(); }
	public void setWorldBorder(Optional<WorldBorder.Properties> worldBorder) { throw new UnsupportedOperationException(); }
	public Difficulty getDifficulty() { throw new UnsupportedOperationException(); }
	public void setDifficulty(Difficulty difficulty) { throw new UnsupportedOperationException(); }
	public boolean isDifficultyLocked() { throw new UnsupportedOperationException(); }
	public void setDifficultyLocked(boolean difficultyLocked) { throw new UnsupportedOperationException(); }
	public Timer<MinecraftServer> getScheduledEvents() { throw new UnsupportedOperationException(); }
	public void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) { throw new UnsupportedOperationException(); }
	public GeneratorOptions getGeneratorOptions() { throw new UnsupportedOperationException(); }
	public boolean isFlatWorld() { throw new UnsupportedOperationException(); }
	public boolean isDebugWorld() { throw new UnsupportedOperationException(); }
	public Lifecycle getLifecycle() { throw new UnsupportedOperationException(); }
	public EnderDragonFight.Data getDragonFight() { throw new UnsupportedOperationException(); }
	public void setDragonFight(EnderDragonFight.Data dragonFight) { throw new UnsupportedOperationException(); }
	public DataConfiguration getDataConfiguration() { throw new UnsupportedOperationException(); }
	public void updateLevelInfo(DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	public NbtCompound getCustomBossEvents() { throw new UnsupportedOperationException(); }
	public void setCustomBossEvents(NbtCompound customBossEvents) { throw new UnsupportedOperationException(); }
	public int getWanderingTraderSpawnDelay() { throw new UnsupportedOperationException(); }
	public void setWanderingTraderSpawnDelay(int wanderingTraderSpawnDelay) { throw new UnsupportedOperationException(); }
	public int getWanderingTraderSpawnChance() { throw new UnsupportedOperationException(); }
	public void setWanderingTraderSpawnChance(int wanderingTraderSpawnChance) { throw new UnsupportedOperationException(); }
	public UUID getWanderingTraderId() { throw new UnsupportedOperationException(); }
	public void setWanderingTraderId(UUID wanderingTraderId) { throw new UnsupportedOperationException(); }
	public void addServerBrand(String brand, boolean isModded) { throw new UnsupportedOperationException(); }
	public boolean isModded() { throw new UnsupportedOperationException(); }
	public Set<String> getServerBrands() { throw new UnsupportedOperationException(); }
	public Set<String> getRemovedFeatures() { throw new UnsupportedOperationException(); }
	public ServerWorldProperties getMainWorldProperties() { throw new UnsupportedOperationException(); }
	public LevelInfo getLevelInfo() { throw new UnsupportedOperationException(); }
	public enum SpecialProperty {
		NONE, FLAT, DEBUG;
	}
	public LevelProperties() {}
}
