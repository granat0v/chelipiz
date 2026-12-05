package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.MultilineTextWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class RealmsClientIncompatibleScreen extends RealmsScreen {
	private static Text INCOMPATIBLE_TITLE;
	private static Text GAME_VERSION;
	private static Text UNSUPPORTED_SNAPSHOT_VERSION;
	private static Text OUTDATED_STABLE_VERSION;
	private Screen parent;
	private ThreePartsLayoutWidget layout;
	public RealmsClientIncompatibleScreen(Screen parent) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private Text getErrorText() { throw new UnsupportedOperationException(); }
	public RealmsClientIncompatibleScreen() {}
}
