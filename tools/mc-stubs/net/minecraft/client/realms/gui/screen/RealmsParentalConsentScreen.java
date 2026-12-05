package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Urls;
import org.jspecify.annotations.Nullable;

public class RealmsParentalConsentScreen extends RealmsScreen {
	private static Text PRIVACY_INFO_TEXT;
	private static int CONTENT_WIDTH;
	private DirectionalLayoutWidget layout;
	private Screen parent;
	private MultilineTextWidget privacyInfoWidget;
	public RealmsParentalConsentScreen(Screen parent) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public RealmsParentalConsentScreen() {}
}
