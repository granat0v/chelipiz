package net.minecraft.client.gui.screen.world;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.MessageScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.ExperimentalWarningScreen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.tab.GridScreenTab;
import net.minecraft.client.gui.tab.TabManager;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.world.GeneratorOptionsFactory;
import net.minecraft.client.world.GeneratorOptionsHolder;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.ServerDynamicRegistryType;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.resource.DataPackSettings;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.VanillaDataPackProvider;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.SaveLoading;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.integrated.IntegratedServerLoader;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.path.SymlinkFinder;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.SaveProperties;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
import net.minecraft.world.gen.FlatLevelGeneratorPresets;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPreset;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.level.LevelProperties;
import net.minecraft.world.level.WorldGenSettings;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.rule.ServerGameRules;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

public class CreateWorldScreen extends Screen {
	private static int MIN_VERSION;
	private static int BUTTON_WIDTH;
	private static Logger LOGGER;
	private static String TEMP_DIR_PREFIX;
	static Text GAME_MODE_TEXT;
	static Text ENTER_NAME_TEXT;
	static Text EXPERIMENTS_TEXT;
	static Text ALLOW_COMMANDS_INFO_TEXT;
	private static Text PREPARING_TEXT;
	private static int CONTENT_PADDING;
	private static int BUTTON_PADDING;
	public static Identifier TAB_HEADER_BACKGROUND_TEXTURE;
	private ThreePartsLayoutWidget layout;
	public WorldCreator worldCreator;
	private TabManager tabManager;
	private boolean recreated;
	private SymlinkFinder symlinkFinder;
	private CreateWorldCallback callback;
	private Runnable closeCallback;
	private Path dataPackTempDir;
	private ResourcePackManager packManager;
	private TabNavigationWidget tabNavigation;
	public static void show(MinecraftClient client, Runnable runnable) { throw new UnsupportedOperationException(); }
	public static void show(MinecraftClient client, Runnable runnable, CreateWorldCallback callback) { throw new UnsupportedOperationException(); }
	public static void showTestWorld(MinecraftClient client, Runnable runnable) { throw new UnsupportedOperationException(); }
	private static void show(MinecraftClient client, Runnable runnable, Function<SaveLoading.LoadContextSupplierContext, WorldGenSettings> settingsSupplier, GeneratorOptionsFactory generatorOptionsFactory, RegistryKey<WorldPreset> presetKey, CreateWorldCallback callback) { throw new UnsupportedOperationException(); }
	public static CreateWorldScreen create(MinecraftClient client, Runnable runnable, LevelInfo levelInfo, GeneratorOptionsHolder generatorOptionsHolder, Path dataPackTempDir) { throw new UnsupportedOperationException(); }
	public CreateWorldScreen(MinecraftClient client, Runnable runnable, GeneratorOptionsHolder generatorOptionsHolder, Optional<RegistryKey<WorldPreset>> defaultWorldType, OptionalLong seed, CreateWorldCallback callback) { throw new UnsupportedOperationException(); }
	public WorldCreator getWorldCreator() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	private static void showMessage(MinecraftClient client, Text text) { throw new UnsupportedOperationException(); }
	private void createLevel() { throw new UnsupportedOperationException(); }
	private void createAndClearTempDir(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries, LevelProperties levelProperties) { throw new UnsupportedOperationException(); }
	private boolean startServer(CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries, SaveProperties saveProperties) { throw new UnsupportedOperationException(); }
	private LevelInfo createLevelInfo(boolean debugWorld) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void onCloseScreen() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderDarkening(DrawContext context) { throw new UnsupportedOperationException(); }
	private Path getOrCreateDataPackTempDir() { throw new UnsupportedOperationException(); }
	void openExperimentsScreen(DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	void openPackScreen(DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	private void applyDataPacks(ResourcePackManager dataPackManager, boolean fromPackScreen, Consumer<DataConfiguration> configurationSetter) { throw new UnsupportedOperationException(); }
	private void validateDataPacks(ResourcePackManager dataPackManager, DataConfiguration dataConfiguration, Consumer<DataConfiguration> configurationSetter) { throw new UnsupportedOperationException(); }
	private static SaveLoading.ServerConfig createServerConfig(ResourcePackManager dataPackManager, DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	private void clearDataPackTempDir() { throw new UnsupportedOperationException(); }
	private static void copyDataPack(Path srcFolder, Path destFolder, Path dataPackFile) { throw new UnsupportedOperationException(); }
	private static Optional<LevelStorage.Session> createSession(MinecraftClient client, String worldDirectoryName, Path dataPackTempDir) { throw new UnsupportedOperationException(); }
	public static Path copyDataPack(Path srcFolder, MinecraftClient client) { throw new UnsupportedOperationException(); }
	private Pair<Path, ResourcePackManager> getScannedPack(DataConfiguration dataConfiguration) { throw new UnsupportedOperationException(); }
	class GameTab extends GridScreenTab {
		private static Text GAME_TAB_TITLE_TEXT;
		private static Text ALLOW_COMMANDS_TEXT;
		private TextFieldWidget worldNameField;
		public GameTab() { throw new UnsupportedOperationException(); }
	}
	class MoreTab extends GridScreenTab {
		private static Text MORE_TAB_TITLE_TEXT;
		private static Text GAME_RULES_TEXT;
		private static Text DATA_PACKS_TEXT;
		public MoreTab() { throw new UnsupportedOperationException(); }
		private void openGameRulesScreen() { throw new UnsupportedOperationException(); }
	}
	class WorldTab extends GridScreenTab {
		private static Text WORLD_TAB_TITLE_TEXT;
		private static Text AMPLIFIED_GENERATOR_INFO_TEXT;
		private static Text MAP_FEATURES_TEXT;
		private static Text MAP_FEATURES_INFO_TEXT;
		private static Text BONUS_ITEMS_TEXT;
		private static Text ENTER_SEED_TEXT;
		static Text SEED_INFO_TEXT;
		private static int TAB_WIDTH;
		private TextFieldWidget seedField;
		private ButtonWidget customizeButton;
		public WorldTab() { throw new UnsupportedOperationException(); }
		private void openCustomizeScreen() { throw new UnsupportedOperationException(); }
		private CyclingButtonWidget.Values<WorldCreator.WorldType> getWorldTypes() { throw new UnsupportedOperationException(); }
		private static MutableText getWorldTypeNarrationMessage(CyclingButtonWidget<WorldCreator.WorldType> worldTypeButton) { throw new UnsupportedOperationException(); }
	}
	public CreateWorldScreen() {}
}
