package net.minecraft.client.realms.gui.screen;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.Backup;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.realms.task.DownloadTask;
import net.minecraft.client.realms.task.RestoreTask;
import net.minecraft.client.realms.util.RealmsUtil;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class RealmsBackupScreen extends RealmsScreen {
	static Logger LOGGER;
	private static Text BACKUPS_TEXT;
	static Text RESTORE_TEXT;
	static Text CHANGES_TOOLTIP;
	private static Text NO_BACKUPS_TEXT;
	private static Text DOWNLOAD_TEXT;
	private static String UPLOADED;
	private static int BUTTON_MARGIN;
	public static DateTimeFormatter FORMATTER;
	public RealmsConfigureWorldScreen parent;
	public List<Backup> backups;
	public RealmsBackupScreen.BackupObjectSelectionList selectionList;
	public ThreePartsLayoutWidget layout;
	private int slotId;
	public ButtonWidget downloadButton;
	public RealmsServer serverData;
	public boolean noBackups;
	public RealmsBackupScreen(RealmsConfigureWorldScreen parent, RealmsServer serverData, int slotId) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	private void startBackupFetcher() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void downloadClicked() { throw new UnsupportedOperationException(); }
	class BackupObjectSelectionList extends ElementListWidget<RealmsBackupScreen.BackupObjectSelectionListEntry> {
		private static int ENTRY_HEIGHT;
		public BackupObjectSelectionList() { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
	}
	class BackupObjectSelectionListEntry extends ElementListWidget.Entry<RealmsBackupScreen.BackupObjectSelectionListEntry> {
		private static int BUTTON_PADDING;
		private Backup mBackup;
		private ButtonWidget restoreButton;
		private ButtonWidget changesButton;
		private List<ClickableWidget> buttons;
		public BackupObjectSelectionListEntry(Backup backup) { throw new UnsupportedOperationException(); }
		private MutableText getNarration(Supplier<MutableText> messageSupplier) { throw new UnsupportedOperationException(); }
		private void updateChangeList(Backup backup) { throw new UnsupportedOperationException(); }
		private void addChange(String metadataKey) { throw new UnsupportedOperationException(); }
		private void restore() { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public BackupObjectSelectionListEntry() {}
	}
	public RealmsBackupScreen() {}
}
