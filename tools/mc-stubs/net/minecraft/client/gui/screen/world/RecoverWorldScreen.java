package net.minecraft.client.gui.screen.world;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.*;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.nbt.NbtCrashException;
import net.minecraft.nbt.NbtException;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Urls;
import net.minecraft.world.level.storage.LevelStorage;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class RecoverWorldScreen extends Screen {
	private static Logger LOGGER;
	private static int BUTTON_WIDTH;
	private static Text TITLE_TEXT;
	private static Text BUG_TRACKER_TEXT;
	private static Text RESTORE_TEXT;
	private static Text NO_FALLBACK_TEXT;
	private static Text DONE_TITLE_TEXT;
	private static Text DONE_SUCCESS_TEXT;
	private static Text DONE_FAILED_TEXT;
	private static Text ISSUE_NONE_TEXT;
	private static Text MISSING_FILE_TEXT;
	private BooleanConsumer callback;
	private DirectionalLayoutWidget layout;
	private Text message;
	private MultilineTextWidget messageWidget;
	private MultilineTextWidget exceptionWidget;
	private LevelStorage.Session session;
	public RecoverWorldScreen(MinecraftClient client, BooleanConsumer callback, LevelStorage.Session session) { throw new UnsupportedOperationException(); }
	private void tryRestore(MinecraftClient client) { throw new UnsupportedOperationException(); }
	private Text toText(LevelStorage.Session session, boolean old, Exception exception) { throw new UnsupportedOperationException(); }
	private Exception getLoadingException(LevelStorage.Session session, boolean old) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public RecoverWorldScreen() {}
}
