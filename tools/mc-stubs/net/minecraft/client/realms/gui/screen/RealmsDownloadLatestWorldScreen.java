package net.minecraft.client.realms.gui.screen;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.RateLimiter;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.realms.FileDownload;
import net.minecraft.client.realms.SizeUnit;
import net.minecraft.client.realms.dto.WorldDownload;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class RealmsDownloadLatestWorldScreen extends RealmsScreen {
	private static Logger LOGGER;
	private static ReentrantLock DOWNLOAD_LOCK;
	private static int PROGRESS_BAR_WIDTH;
	private static int PROGRESS_BAR_TOP;
	private static int PROGRESS_BAR_BOTTOM;
	private static int PROGRESS_BAR_BORDER;
	private Screen parent;
	private WorldDownload worldDownload;
	private Text downloadTitle;
	private RateLimiter narrationRateLimiter;
	private ButtonWidget cancelButton;
	private String worldName;
	private RealmsDownloadLatestWorldScreen.DownloadStatus downloadStatus;
	private Text downloadError;
	private Text status;
	private String progress;
	private boolean cancelled;
	private boolean showDots;
	private boolean finished;
	private boolean extracting;
	private Long previousWrittenBytes;
	private Long previousTimeSnapshot;
	private long bytesPerSecond;
	private int animTick;
	private static String[] DOTS;
	private int dotIndex;
	private boolean checked;
	private BooleanConsumer onBack;
	public RealmsDownloadLatestWorldScreen(Screen parent, WorldDownload worldDownload, String worldName, BooleanConsumer onBack) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	private void checkDownloadSize() { throw new UnsupportedOperationException(); }
	private long getContentLength(String downloadLink) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private Text getNarration() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void drawDots(DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawProgressBar(DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawDownloadSpeed(DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawDownloadSpeed0(DrawContext context, long bytesPerSecond) { throw new UnsupportedOperationException(); }
	private void downloadSave() { throw new UnsupportedOperationException(); }
	private void downloadCancelled() { throw new UnsupportedOperationException(); }
	public static class DownloadStatus {
		public long bytesWritten;
		public long totalBytes;
	}
	public RealmsDownloadLatestWorldScreen() {}
}
