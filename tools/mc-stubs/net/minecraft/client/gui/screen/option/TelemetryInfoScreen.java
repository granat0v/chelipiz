package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.option.GameOptions;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Urls;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public class TelemetryInfoScreen extends Screen {
	private static Text TITLE_TEXT;
	private static Text DESCRIPTION_TEXT;
	private static Text PRIVACY_STATEMENT_TEXT;
	private static Text GIVE_FEEDBACK_TEXT;
	private static Text SHOW_DATA_TEXT;
	private static Text OPT_IN_DESCRIPTION_TEXT;
	private static int MARGIN;
	private static boolean OPTIONAL_TELEMETRY_ENABLED_BY_API;
	private Screen parent;
	private GameOptions options;
	private ThreePartsLayoutWidget layout;
	private TelemetryEventWidget telemetryEventWidget;
	private MultilineTextWidget textWidget;
	private CheckboxWidget optInCheckbox;
	private double scroll;
	public TelemetryInfoScreen(Screen parent, GameOptions options) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	private void updateOptIn(ClickableWidget checkbox, boolean checked) { throw new UnsupportedOperationException(); }
	private void openPrivacyStatementPage(ButtonWidget button) { throw new UnsupportedOperationException(); }
	private void openFeedbackPage(ButtonWidget button) { throw new UnsupportedOperationException(); }
	private void openLogDirectory(ButtonWidget button) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public TelemetryInfoScreen() {}
}
