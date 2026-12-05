package net.minecraft.world.level;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.rule.GameRules;
import org.slf4j.Logger;

public final class LevelInfo {
	private static Logger LOGGER;
	private String name;
	private GameMode gameMode;
	private boolean hardcore;
	private Difficulty difficulty;
	private boolean allowCommands;
	private GameRules gameRules;
	private DataConfiguration dataConfiguration;
	public LevelInfo(String name, GameMode gameMode, boolean hardcore, Difficulty difficulty, boolean allowCommands, GameRules gameRules, DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	public static LevelInfo fromDynamic(Dynamic<?> dynamic, DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	public String getLevelName() { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	public Difficulty getDifficulty() { throw new UnsupportedOperationException(); }
	public boolean areCommandsAllowed() { throw new UnsupportedOperationException(); }
	public GameRules getGameRules() { throw new UnsupportedOperationException(); }
	public DataConfiguration getDataConfiguration() { throw new UnsupportedOperationException(); }
	public LevelInfo withGameMode(GameMode mode) { throw new UnsupportedOperationException(); }
	public LevelInfo withDifficulty(Difficulty newDifficulty) { throw new UnsupportedOperationException(); }
	public LevelInfo withDataConfiguration(DataConfiguration newDataConfiguration) { throw new UnsupportedOperationException(); }
	public LevelInfo withCopiedGameRules() { throw new UnsupportedOperationException(); }
	public LevelInfo() {}
}
