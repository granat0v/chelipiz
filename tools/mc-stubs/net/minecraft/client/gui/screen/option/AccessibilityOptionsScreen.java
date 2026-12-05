package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Urls;
import java.util.Arrays;

public class AccessibilityOptionsScreen extends GameOptionsScreen {
	public static Text TITLE_TEXT;
	private static SimpleOption<?>[] getOptions(GameOptions gameOptions) { throw new UnsupportedOperationException(); }
	public AccessibilityOptionsScreen(Screen parent, GameOptions gameOptions) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void addOptions() { throw new UnsupportedOperationException(); }
	protected void initFooter() { throw new UnsupportedOperationException(); }
	protected boolean allowRotatingPanorama() { throw new UnsupportedOperationException(); }
	private boolean isMinecartImprovementsExperimentEnabled() { throw new UnsupportedOperationException(); }
	public AccessibilityOptionsScreen() {}
}
