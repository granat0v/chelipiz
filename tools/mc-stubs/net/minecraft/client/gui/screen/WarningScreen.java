package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.widget.*;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public abstract class WarningScreen extends Screen {
	private static int CONTENT_WIDTH;
	private Text messageText;
	private Text checkMessage;
	private Text narratedText;
	protected CheckboxWidget checkbox;
	private ScrollableTextWidget textWidget;
	private SimplePositioningWidget positioningWidget;
	public WarningScreen(Text header, Text message, Text narratedText) { throw new UnsupportedOperationException(); }
	public WarningScreen(Text header, Text messageText, Text checkMessage, Text narratedText) { throw new UnsupportedOperationException(); }
	protected abstract LayoutWidget getLayout();
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public WarningScreen() {}
}
