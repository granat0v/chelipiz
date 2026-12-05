package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.widget.*;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public class DisconnectedScreen extends Screen {
	private static Text TO_MENU_TEXT;
	private static Text TO_TITLE_TEXT;
	private static Text REPORT_TO_SERVER_TEXT;
	private static Text OPEN_REPORT_DIR_TEXT;
	private Screen parent;
	private DisconnectionInfo info;
	private Text buttonLabel;
	private DirectionalLayoutWidget grid;
	public DisconnectedScreen(Screen parent, Text title, Text reason) { throw new UnsupportedOperationException(); }
	public DisconnectedScreen(Screen parent, Text title, Text reason, Text buttonLabel) { throw new UnsupportedOperationException(); }
	public DisconnectedScreen(Screen parent, Text title, DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	public DisconnectedScreen(Screen parent, Text title, DisconnectionInfo info, Text buttonLabel) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public DisconnectedScreen() {}
}
