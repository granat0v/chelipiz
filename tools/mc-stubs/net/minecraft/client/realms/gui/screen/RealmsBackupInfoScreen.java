package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.client.realms.dto.Backup;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import java.util.Locale;

public class RealmsBackupInfoScreen extends RealmsScreen {
	private static Text TITLE;
	private static Text UNKNOWN;
	private Screen parent;
	public Backup backup;
	public ThreePartsLayoutWidget layout;
	private RealmsBackupInfoScreen.BackupInfoList backupInfoList;
	public RealmsBackupInfoScreen(Screen parent, Backup backup) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	Text checkForSpecificMetadata(String key, String string) { throw new UnsupportedOperationException(); }
	private Text gameDifficultyMetadata(String value) { throw new UnsupportedOperationException(); }
	private Text gameModeMetadata(String value) { throw new UnsupportedOperationException(); }
	private Text getWorldTypeText(String string) { throw new UnsupportedOperationException(); }
	class BackupInfoList extends AlwaysSelectedEntryListWidget<RealmsBackupInfoScreen.BackupInfoListEntry> {
		public BackupInfoList(MinecraftClient client) { throw new UnsupportedOperationException(); }
		public BackupInfoList() {}
	}
	class BackupInfoListEntry extends AlwaysSelectedEntryListWidget.Entry<RealmsBackupInfoScreen.BackupInfoListEntry> {
		private static Text TEMPLATE_NAME_TEXT;
		private static Text GAME_DIFFICULTY_TEXT;
		private static Text NAME_TEXT;
		private static Text GAME_SERVER_VERSION_TEXT;
		private static Text UPLOADED_TEXT;
		private static Text ENABLED_PACK_TEXT;
		private static Text DESCRIPTION_TEXT;
		private static Text GAME_MODE_TEXT;
		private static Text SEED_TEXT;
		private static Text WORLD_TYPE_TEXT;
		private static Text UNDEFINED_TEXT;
		private String key;
		private String value;
		private Text keyText;
		private Text valueText;
		public BackupInfoListEntry(String key, String value) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		private Text getTextFromKey(String key) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public BackupInfoListEntry() {}
	}
	public RealmsBackupInfoScreen() {}
}
