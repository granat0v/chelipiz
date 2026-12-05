package net.minecraft.client.gui.screen.multiplayer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.WarningScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.LayoutWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class MultiplayerWarningScreen extends WarningScreen {
	private static Text HEADER;
	private static Text MESSAGE;
	private static Text CHECK_MESSAGE;
	private static Text NARRATED_TEXT;
	private Screen parent;
	public MultiplayerWarningScreen(Screen parent) { throw new UnsupportedOperationException(); }
	protected LayoutWidget getLayout() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public MultiplayerWarningScreen() {}
}
