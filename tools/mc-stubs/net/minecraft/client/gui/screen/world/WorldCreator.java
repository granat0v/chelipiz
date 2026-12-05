package net.minecraft.client.gui.screen.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.GeneratorOptionsHolder;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.registry.tag.WorldPresetTags;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.text.Text;
import net.minecraft.util.path.PathUtil;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPreset;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.function.Consumer;

public class WorldCreator {
	private static Text NEW_WORLD_NAME;
	private List<Consumer<WorldCreator>> listeners;
	private String worldName;
	private WorldCreator.Mode gameMode;
	private Difficulty difficulty;
	private Boolean cheatsEnabled;
	private String seed;
	private boolean generateStructures;
	private boolean bonusChestEnabled;
	private Path savesDirectory;
	private String worldDirectoryName;
	private GeneratorOptionsHolder generatorOptionsHolder;
	private WorldCreator.WorldType worldType;
	private List<WorldCreator.WorldType> normalWorldTypes;
	private List<WorldCreator.WorldType> extendedWorldTypes;
	private GameRules gameRules;
	public WorldCreator(Path savesDirectory, GeneratorOptionsHolder generatorOptionsHolder, Optional<RegistryKey<WorldPreset>> defaultWorldType, OptionalLong seed) { throw new UnsupportedOperationException(); }
	public void addListener(Consumer<WorldCreator> listener) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	public void setWorldName(String worldName) { throw new UnsupportedOperationException(); }
	private String toDirectoryName(String worldName) { throw new UnsupportedOperationException(); }
	public String getWorldName() { throw new UnsupportedOperationException(); }
	public String getWorldDirectoryName() { throw new UnsupportedOperationException(); }
	public void setGameMode(WorldCreator.Mode gameMode) { throw new UnsupportedOperationException(); }
	public WorldCreator.Mode getGameMode() { throw new UnsupportedOperationException(); }
	public void setDifficulty(Difficulty difficulty) { throw new UnsupportedOperationException(); }
	public Difficulty getDifficulty() { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	public void setCheatsEnabled(boolean cheatsEnabled) { throw new UnsupportedOperationException(); }
	public boolean areCheatsEnabled() { throw new UnsupportedOperationException(); }
	public void setSeed(String seed) { throw new UnsupportedOperationException(); }
	public String getSeed() { throw new UnsupportedOperationException(); }
	public void setGenerateStructures(boolean generateStructures) { throw new UnsupportedOperationException(); }
	public boolean shouldGenerateStructures() { throw new UnsupportedOperationException(); }
	public void setBonusChestEnabled(boolean bonusChestEnabled) { throw new UnsupportedOperationException(); }
	public boolean isBonusChestEnabled() { throw new UnsupportedOperationException(); }
	public void setGeneratorOptionsHolder(GeneratorOptionsHolder generatorOptionsHolder) { throw new UnsupportedOperationException(); }
	public GeneratorOptionsHolder getGeneratorOptionsHolder() { throw new UnsupportedOperationException(); }
	public void applyModifier(GeneratorOptionsHolder.RegistryAwareModifier modifier) { throw new UnsupportedOperationException(); }
	protected boolean updateDataConfiguration(DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	public boolean isDebug() { throw new UnsupportedOperationException(); }
	public void setWorldType(WorldCreator.WorldType worldType) { throw new UnsupportedOperationException(); }
	public WorldCreator.WorldType getWorldType() { throw new UnsupportedOperationException(); }
	public LevelScreenProvider getLevelScreenProvider() { throw new UnsupportedOperationException(); }
	public List<WorldCreator.WorldType> getNormalWorldTypes() { throw new UnsupportedOperationException(); }
	public List<WorldCreator.WorldType> getExtendedWorldTypes() { throw new UnsupportedOperationException(); }
	private void updateWorldTypeLists() { throw new UnsupportedOperationException(); }
	private static Optional<RegistryEntry<WorldPreset>> getWorldPreset(GeneratorOptionsHolder generatorOptionsHolder, Optional<RegistryKey<WorldPreset>> key) { throw new UnsupportedOperationException(); }
	private static Optional<List<WorldCreator.WorldType>> getWorldPresetList(Registry<WorldPreset> registry, TagKey<WorldPreset> tag) { throw new UnsupportedOperationException(); }
	public void setGameRules(GameRules gameRules) { throw new UnsupportedOperationException(); }
	public GameRules getGameRules() { throw new UnsupportedOperationException(); }
	public enum Mode {
		SURVIVAL, HARDCORE, CREATIVE, DEBUG;
		Mode() {}
		public GameMode defaultGameMode;
		public Text name;
		private Text info;
		Mode(String name, GameMode defaultGameMode) { throw new UnsupportedOperationException(); }
		public Text getInfo() { throw new UnsupportedOperationException(); }
	}
	public record WorldType(RegistryEntry<WorldPreset> preset) {
		private static Text CUSTOM_GENERATOR_TEXT;
		public Text getName() { throw new UnsupportedOperationException(); }
		public boolean isAmplified() { throw new UnsupportedOperationException(); }
	}
	public WorldCreator() {}
}
