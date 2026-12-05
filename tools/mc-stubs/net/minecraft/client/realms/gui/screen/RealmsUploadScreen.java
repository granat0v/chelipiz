package net.minecraft.client.realms.gui.screen;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.RateLimiter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.realms.SizeUnit;
import net.minecraft.client.realms.dto.RealmsSettingDto;
import net.minecraft.client.realms.dto.RealmsSlot;
import net.minecraft.client.realms.dto.RealmsWorldOptions;
import net.minecraft.client.realms.exception.RealmsUploadException;
import net.minecraft.client.realms.task.LongRunningTask;
import net.minecraft.client.realms.task.SwitchSlotTask;
import net.minecraft.client.realms.task.WorldCreationTask;
import net.minecraft.client.realms.util.RealmsUploader;
import net.minecraft.client.realms.util.UploadProgress;
import net.minecraft.client.realms.util.UploadProgressTracker;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.world.level.storage.LevelSummary;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletionException;
import java.util.concurrent.atomic.AtomicReference;

public class RealmsUploadScreen extends RealmsScreen implements UploadProgressTracker {
	private static int PROGRESS_BAR_WIDTH;
	private static int PROGRESS_BAR_TOP;
	private static int PROGRESS_BAR_BOTTOM;
	private static int PROGRESS_BAR_BORDER;
	private static String[] DOTS;
	private static Text VERIFYING_TEXT;
	private RealmsCreateWorldScreen parent;
	private LevelSummary selectedLevel;
	private WorldCreationTask creationTask;
	private long worldId;
	private int slotId;
	public AtomicReference< RealmsUploader> uploader;
	private UploadProgress uploadProgress;
	private RateLimiter narrationRateLimiter;
	private Text [] statusTexts;
	private Text status;
	private String progress;
	private boolean cancelled;
	private boolean uploadFinished;
	private boolean showDots;
	private boolean uploadStarted;
	private ButtonWidget backButton;
	private ButtonWidget cancelButton;
	private int animTick;
	private ThreePartsLayoutWidget layout;
	public RealmsUploadScreen(WorldCreationTask creationTask, long worldId, int slotId, RealmsCreateWorldScreen parent, LevelSummary selectedLevel) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	private void onBack() { throw new UnsupportedOperationException(); }
	private void onCancel() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void drawProgressBar(DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawUploadSpeed(DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawUploadSpeed0(DrawContext context, long bytesPerSecond) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private Text getNarration() { throw new UnsupportedOperationException(); }
	private void upload() { throw new UnsupportedOperationException(); }
	private void setStatusTexts(Text ... statusTexts) { throw new UnsupportedOperationException(); }
	public UploadProgress getUploadProgress() { throw new UnsupportedOperationException(); }
	public void updateProgressDisplay() { throw new UnsupportedOperationException(); }
	public RealmsUploadScreen() {}
}
