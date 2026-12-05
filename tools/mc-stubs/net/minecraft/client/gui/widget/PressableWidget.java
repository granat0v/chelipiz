package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.input.AbstractInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public abstract class PressableWidget extends ClickableWidget.InactivityIndicatingWidget {
	protected static int TEXT_MARGIN;
	private static ButtonTextures TEXTURES;
	private Supplier<Boolean> focusOverride;
	public PressableWidget(int x, int y, int width, int height, Text text) { throw new UnsupportedOperationException(); }
	public abstract void onPress(AbstractInput input);
	protected final void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected abstract void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks);
	protected void drawLabel(DrawnTextConsumer drawer) { throw new UnsupportedOperationException(); }
	protected final void drawButton(DrawContext context) { throw new UnsupportedOperationException(); }
	public void onClick(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void setFocusOverride(Supplier<Boolean> focusOverride) { throw new UnsupportedOperationException(); }
	public PressableWidget() {}
}
