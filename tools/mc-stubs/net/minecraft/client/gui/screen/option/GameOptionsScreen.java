package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public abstract class GameOptionsScreen extends Screen {
	protected Screen parent;
	protected GameOptions gameOptions;
	protected OptionListWidget body;
	public ThreePartsLayoutWidget layout;
	public GameOptionsScreen(Screen parent, GameOptions gameOptions, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void initHeader() { throw new UnsupportedOperationException(); }
	protected void initBody() { throw new UnsupportedOperationException(); }
	protected abstract void addOptions();
	protected void initFooter() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void update(SimpleOption<?> option) { throw new UnsupportedOperationException(); }
	public GameOptionsScreen() {}
}
