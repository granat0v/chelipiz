package net.minecraft.client.gui.screen.pack;

import com.google.common.collect.Maps;
import com.google.common.hash.Hashing;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.NoticeScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SymlinkWarningScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.resource.*;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.path.SymlinkEntry;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PackScreen extends Screen {
	static Logger LOGGER;
	private static Text AVAILABLE_TITLE;
	private static Text SELECTED_TITLE;
	private static Text OPEN_FOLDER;
	private static Text SEARCH_BOX_PLACEHOLDER;
	private static int PACK_LIST_WIDTH;
	private static int HEADER_SPACING;
	private static int SEARCH_BOX_HEIGHT;
	private static Text DROP_INFO;
	private static Text FOLDER_INFO;
	private static int BUTTON_HEIGHT;
	private static Identifier UNKNOWN_PACK;
	private ThreePartsLayoutWidget layout;
	private ResourcePackOrganizer organizer;
	private PackScreen.DirectoryWatcher directoryWatcher;
	private long refreshTimeout;
	private PackListWidget availablePackList;
	private PackListWidget selectedPackList;
	private TextFieldWidget searchBox;
	private Path file;
	private ButtonWidget doneButton;
	private Map<String, Identifier> iconTextures;
	public PackScreen(ResourcePackManager resourcePackManager, Consumer<ResourcePackManager> applier, Path file, Text title) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void closeDirectoryWatcher() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	private void setSearch(String search) { throw new UnsupportedOperationException(); }
	private void filter(String search, Stream<ResourcePackOrganizer.Pack> packs, PackListWidget listWidget) { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void updatePackLists(ResourcePackOrganizer.AbstractPack focused) { throw new UnsupportedOperationException(); }
	private void refresh() { throw new UnsupportedOperationException(); }
	protected static void copyPacks(MinecraftClient client, List<Path> srcPaths, Path destPath) { throw new UnsupportedOperationException(); }
	public void onFilesDropped(List<Path> paths) { throw new UnsupportedOperationException(); }
	private static Stream<String> streamFileNames(Collection<Path> paths) { throw new UnsupportedOperationException(); }
	private Identifier loadPackIcon(TextureManager textureManager, ResourcePackProfile resourcePackProfile) { throw new UnsupportedOperationException(); }
	private Identifier getPackIconTexture(ResourcePackProfile resourcePackProfile) { throw new UnsupportedOperationException(); }
	static class DirectoryWatcher implements AutoCloseable {
		private WatchService watchService;
		private Path path;
		public DirectoryWatcher(Path path) throws IOException { throw new UnsupportedOperationException(); }
		public static PackScreen.DirectoryWatcher create(Path path) { throw new UnsupportedOperationException(); }
		private void watchDirectory(Path path) throws IOException { throw new UnsupportedOperationException(); }
		public boolean pollForChange() throws IOException { throw new UnsupportedOperationException(); }
		public void close() throws IOException { throw new UnsupportedOperationException(); }
		public DirectoryWatcher() {}
	}
	public PackScreen() {}
}
