package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.NarratedMultilineTextWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class OutOfMemoryScreen extends Screen {
	private static Text TITLE;
	private static Text MESSAGE;
	private static int MAX_TEXT_WIDTH;
	private ThreePartsLayoutWidget layout;
	public OutOfMemoryScreen() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
}
