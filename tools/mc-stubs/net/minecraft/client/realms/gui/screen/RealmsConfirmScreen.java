package net.minecraft.client.realms.gui.screen;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class RealmsConfirmScreen extends RealmsScreen {
	protected BooleanConsumer callback;
	private Text title1;
	private Text title2;
	public RealmsConfirmScreen(BooleanConsumer callback, Text title1, Text title2) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public RealmsConfirmScreen() {}
}
