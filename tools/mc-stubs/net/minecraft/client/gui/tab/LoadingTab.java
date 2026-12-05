package net.minecraft.client.gui.tab;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.LoadingWidget;
import net.minecraft.client.gui.widget.SimplePositioningWidget;
import net.minecraft.text.Text;
import java.util.function.Consumer;

public class LoadingTab implements Tab {
	private static int LOADING_WIDGET_BOTTOM_MARGIN;
	private static float CENTER_ALIGNMENT;
	private Text title;
	private Text narratedHint;
	protected DirectionalLayoutWidget layout;
	public LoadingTab(TextRenderer textRenderer, Text title, Text narratedHint) { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public Text getNarratedHint() { throw new UnsupportedOperationException(); }
	public void forEachChild(Consumer<ClickableWidget> consumer) { throw new UnsupportedOperationException(); }
	public void refreshGrid(ScreenRect tabArea) { throw new UnsupportedOperationException(); }
	public LoadingTab() {}
}
