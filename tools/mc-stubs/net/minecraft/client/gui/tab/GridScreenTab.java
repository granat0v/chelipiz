package net.minecraft.client.gui.tab;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.GridWidget;
import net.minecraft.client.gui.widget.SimplePositioningWidget;
import net.minecraft.text.Text;
import java.util.function.Consumer;

public class GridScreenTab implements Tab {
	private static float VERTICAL_ALIGNMENT;
	private static float HORIZONTAL_ALIGNMENT;
	private Text title;
	protected GridWidget grid;
	public GridScreenTab(Text title) { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public Text getNarratedHint() { throw new UnsupportedOperationException(); }
	public void forEachChild(Consumer<ClickableWidget> consumer) { throw new UnsupportedOperationException(); }
	public void refreshGrid(ScreenRect tabArea) { throw new UnsupportedOperationException(); }
	public GridScreenTab() {}
}
