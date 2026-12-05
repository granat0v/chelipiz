package net.minecraft.client.gui.screen.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Urls;
import net.minecraft.util.Util;
import java.net.URI;

public class SymlinkWarningScreen extends Screen {
	private static int BUTTON_WIDTH;
	private static Text WORLD_TITLE;
	private static Text WORLD_MESSAGE;
	private static Text PACK_TITLE;
	private static Text PACK_MESSAGE;
	private Text message;
	private URI link;
	private Runnable onClose;
	private GridWidget grid;
	public SymlinkWarningScreen(Text title, Text message, URI link, Runnable onClose) { throw new UnsupportedOperationException(); }
	public static Screen world(Runnable onClose) { throw new UnsupportedOperationException(); }
	public static Screen pack(Runnable onClose) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public SymlinkWarningScreen() {}
}
