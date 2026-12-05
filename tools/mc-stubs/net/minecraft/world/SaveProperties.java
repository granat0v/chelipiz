package net.minecraft.world;

import com.mojang.serialization.Lifecycle;
import net.minecraft.entity.boss.dragon.EnderDragonFight;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.level.ServerWorldProperties;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.Set;

public interface SaveProperties {
	public static final int ANVIL_FORMAT_ID = 0;
	public static final int MCREGION_FORMAT_ID = 0;
	DataConfiguration getDataConfiguration();
	void updateLevelInfo(DataConfiguration dataConfiguration);
	boolean isModded();
	Set<String> getServerBrands();
	Set<String> getRemovedFeatures();
	void addServerBrand(String brand, boolean modded);
	default void populateCrashReport(CrashReportSection section) { throw new UnsupportedOperationException(); }
	default String getFormatName(int id) { throw new UnsupportedOperationException(); }
	NbtCompound getCustomBossEvents();
	void setCustomBossEvents(NbtCompound customBossEvents);
	ServerWorldProperties getMainWorldProperties();
	LevelInfo getLevelInfo();
	NbtCompound cloneWorldNbt(DynamicRegistryManager registryManager, NbtCompound playerNbt);
	boolean isHardcore();
	int getVersion();
	String getLevelName();
	GameMode getGameMode();
	void setGameMode(GameMode gameMode);
	boolean areCommandsAllowed();
	Difficulty getDifficulty();
	void setDifficulty(Difficulty difficulty);
	boolean isDifficultyLocked();
	void setDifficultyLocked(boolean difficultyLocked);
	GameRules getGameRules();
	NbtCompound getPlayerData();
	EnderDragonFight.Data getDragonFight();
	void setDragonFight(EnderDragonFight.Data dragonFight);
	GeneratorOptions getGeneratorOptions();
	boolean isFlatWorld();
	boolean isDebugWorld();
	Lifecycle getLifecycle();
	default FeatureSet getEnabledFeatures() { throw new UnsupportedOperationException(); }
}
