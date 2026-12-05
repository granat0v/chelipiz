package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.CreditsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Urls;

public class CreditsAndAttributionScreen extends Screen {
	private static int SPACING;
	private static int BUTTON_WIDTH;
	private static Text TITLE;
	private static Text CREDITS_TEXT;
	private static Text ATTRIBUTION_TEXT;
	private static Text LICENSE_TEXT;
	private Screen parent;
	private ThreePartsLayoutWidget layout;
	public CreditsAndAttributionScreen(Screen parent) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	private void openCredits() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public CreditsAndAttributionScreen() {}
}
