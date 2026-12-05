package net.minecraft.client.gui.screen.world;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.*;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.SquareWidgetEntry;
import net.minecraft.client.gui.widget.TextWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.world.GeneratorOptionsHolder;
import net.minecraft.nbt.NbtCrashException;
import net.minecraft.nbt.NbtException;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.path.SymlinkEntry;
import net.minecraft.util.path.SymlinkValidationException;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.level.storage.LevelStorageException;
import net.minecraft.world.level.storage.LevelSummary;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.*;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.Consumer;

public class WorldListWidget extends AlwaysSelectedEntryListWidget<WorldListWidget.Entry> {
	public static DateTimeFormatter DATE_FORMAT;
	static Identifier ERROR_HIGHLIGHTED_TEXTURE;
	static Identifier ERROR_TEXTURE;
	static Identifier MARKED_JOIN_HIGHLIGHTED_TEXTURE;
	static Identifier MARKED_JOIN_TEXTURE;
	static Identifier WARNING_HIGHLIGHTED_TEXTURE;
	static Identifier WARNING_TEXTURE;
	static Identifier JOIN_HIGHLIGHTED_TEXTURE;
	static Identifier JOIN_TEXTURE;
	static Logger LOGGER;
	static Text FROM_NEWER_VERSION_FIRST_LINE;
	static Text FROM_NEWER_VERSION_SECOND_LINE;
	static Text SNAPSHOT_FIRST_LINE;
	static Text SNAPSHOT_SECOND_LINE;
	static Text LOCKED_TEXT;
	static Text CONVERSION_TOOLTIP;
	static Text INCOMPATIBLE_TOOLTIP;
	static Text EXPERIMENTAL_TEXT;
	private Screen parent;
	private CompletableFuture<List<LevelSummary>> levelsFuture;
	private List<LevelSummary> levels;
	private WorldListWidget.LoadingEntry loadingEntry;
	public WorldListWidget.WorldListType worldListType;
	private String search;
	private boolean failedToGetLevels;
	private Consumer<LevelSummary> selectionCallback;
	public Consumer<WorldListWidget.WorldEntry> confirmationCallback;
	public WorldListWidget(Screen parent, MinecraftClient client, int width, int height, String search, WorldListWidget predecessor, Consumer<LevelSummary> selectionCallback, Consumer<WorldListWidget.WorldEntry> confirmationCallback, WorldListWidget.WorldListType worldListType) { throw new UnsupportedOperationException(); }
	protected void clearEntries() { throw new UnsupportedOperationException(); }
	private List<LevelSummary> tryGet() { throw new UnsupportedOperationException(); }
	public void load() { throw new UnsupportedOperationException(); }
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void show(List<LevelSummary> summaries) { throw new UnsupportedOperationException(); }
	public void setSearch(String search) { throw new UnsupportedOperationException(); }
	private CompletableFuture<List<LevelSummary>> loadLevels() { throw new UnsupportedOperationException(); }
	private void showSummaries(String search, List<LevelSummary> summaries) { throw new UnsupportedOperationException(); }
	private boolean shouldShow(String search, LevelSummary summary) { throw new UnsupportedOperationException(); }
	private void narrateScreenIfNarrationEnabled() { throw new UnsupportedOperationException(); }
	private void showUnableToLoadScreen(Text message) { throw new UnsupportedOperationException(); }
	public int getRowWidth() { throw new UnsupportedOperationException(); }
	public void setSelected(WorldListWidget.Entry entry) { throw new UnsupportedOperationException(); }
	public Optional<WorldListWidget.WorldEntry> getSelectedAsOptional() { throw new UnsupportedOperationException(); }
	public void refresh() { throw new UnsupportedOperationException(); }
	public Screen getParent() { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private MinecraftClient client;
		private Screen parent;
		private int width;
		private int height;
		private String search;
		private WorldListWidget.WorldListType worldListType;
		private WorldListWidget predecessor;
		private Consumer<LevelSummary> selectionCallback;
		private Consumer<WorldListWidget.WorldEntry> confirmationCallback;
		public Builder(MinecraftClient client, Screen parent) { throw new UnsupportedOperationException(); }
		public WorldListWidget.Builder width(int width) { throw new UnsupportedOperationException(); }
		public WorldListWidget.Builder height(int height) { throw new UnsupportedOperationException(); }
		public WorldListWidget.Builder search(String search) { throw new UnsupportedOperationException(); }
		public WorldListWidget.Builder predecessor(WorldListWidget predecessor) { throw new UnsupportedOperationException(); }
		public WorldListWidget.Builder selectionCallback(Consumer<LevelSummary> selectionCallback) { throw new UnsupportedOperationException(); }
		public WorldListWidget.Builder confirmationCallback(Consumer<WorldListWidget.WorldEntry> confirmationCallback) { throw new UnsupportedOperationException(); }
		public WorldListWidget.Builder uploadWorld() { throw new UnsupportedOperationException(); }
		public WorldListWidget toWidget() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public static final class EmptyListEntry extends WorldListWidget.Entry {
		private TextWidget widget;
		public EmptyListEntry(Text text, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public EmptyListEntry() {}
	}
	public abstract static class Entry extends AlwaysSelectedEntryListWidget.Entry<WorldListWidget.Entry> implements AutoCloseable {
		public void close() { throw new UnsupportedOperationException(); }
		public LevelSummary getLevel() { throw new UnsupportedOperationException(); }
	}
	public static class LoadingEntry extends WorldListWidget.Entry {
		private static Text LOADING_LIST_TEXT;
		private MinecraftClient client;
		public LoadingEntry(MinecraftClient client) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public LoadingEntry() {}
	}
	public final class WorldEntry extends WorldListWidget.Entry implements SquareWidgetEntry {
		private static int ICON_SIZE;
		private WorldListWidget parent;
		private MinecraftClient client;
		private Screen screen;
		public LevelSummary level;
		private WorldIcon icon;
		private TextWidget displayNameWidget;
		private TextWidget nameWidget;
		private TextWidget detailsWidget;
		private Path iconPath;
		public WorldEntry(WorldListWidget parent, LevelSummary level) { throw new UnsupportedOperationException(); }
		private void validateIconPath() { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		private int getTextX() { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public boolean allowConfirmationByKeyboard() { throw new UnsupportedOperationException(); }
		public void play() { throw new UnsupportedOperationException(); }
		public void deleteIfConfirmed() { throw new UnsupportedOperationException(); }
		public void delete() { throw new UnsupportedOperationException(); }
		public void edit() { throw new UnsupportedOperationException(); }
		public void recreate() { throw new UnsupportedOperationException(); }
		private void openReadingWorldScreen() { throw new UnsupportedOperationException(); }
		private void loadIcon() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public String getLevelDisplayName() { throw new UnsupportedOperationException(); }
		public LevelSummary getLevel() { throw new UnsupportedOperationException(); }
		public WorldEntry() {}
	}
	public enum WorldListType {
		SINGLEPLAYER, UPLOAD_WORLD;
	}
	public WorldListWidget() {}
}
