package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.time.Duration;

public class TooltipState {
	private Tooltip tooltip;
	private Duration delay;
	private long renderCheckTime;
	private boolean lastShouldRender;
	public void setDelay(Duration delay) { throw new UnsupportedOperationException(); }
	public void setTooltip(Tooltip tooltip) { throw new UnsupportedOperationException(); }
	public Tooltip getTooltip() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, boolean focused, ScreenRect navigationFocus) { throw new UnsupportedOperationException(); }
	public void appendNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	private TooltipPositioner createPositioner(ScreenRect focus, boolean hovered, boolean focused) { throw new UnsupportedOperationException(); }
}
