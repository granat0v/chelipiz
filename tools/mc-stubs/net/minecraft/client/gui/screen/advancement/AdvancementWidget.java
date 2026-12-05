package net.minecraft.client.gui.screen.advancement;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementDisplay;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.advancement.PlacedAdvancement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextHandler;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.Language;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class AdvancementWidget {
	private static Identifier TITLE_BOX_TEXTURE;
	private static int WIDGET_HEIGHT;
	private static int MAX_WIDGET_WIDTH;
	private static int ICON_OFFSET_X;
	private static int ICON_OFFSET_Y;
	private static int PROGRESS_PADDING;
	private static int DESCRIPTION_PADDING;
	private static int TITLE_OFFSET_X;
	private static int TITLE_MAX_WIDTH;
	private static int MIN_DESCRIPTION_WIDTH;
	private static int LINE_HEIGHT;
	private static int TITLE_BOX_PADDING;
	private static int DESCRIPTION_BOX_PADDING;
	private static int DESCRIPTION_WRAP_THRESHOLD;
	private static int PAGE_HEIGHT;
	private static int[] SPLIT_OFFSET_CANDIDATES;
	private static int COLOR_WHITE;
	private static int COLOR_GREEN;
	private AdvancementTab tab;
	private PlacedAdvancement advancement;
	private AdvancementDisplay display;
	private List<OrderedText> title;
	private int width;
	private List<OrderedText> description;
	private MinecraftClient client;
	private AdvancementWidget parent;
	private List<AdvancementWidget> children;
	private AdvancementProgress progress;
	private int x;
	private int y;
	public AdvancementWidget(AdvancementTab tab, MinecraftClient client, PlacedAdvancement advancement, AdvancementDisplay display) { throw new UnsupportedOperationException(); }
	private int getProgressWidth() { throw new UnsupportedOperationException(); }
	private static float getMaxWidth(TextHandler textHandler, List<StringVisitable> lines) { throw new UnsupportedOperationException(); }
	private List<StringVisitable> wrapDescription(Text text, int boxWidth) { throw new UnsupportedOperationException(); }
	private AdvancementWidget getParent(PlacedAdvancement placed) { throw new UnsupportedOperationException(); }
	public void renderLines(DrawContext context, int originX, int originY, boolean border) { throw new UnsupportedOperationException(); }
	public void renderWidgets(DrawContext context, int originX, int originY) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public void setProgress(AdvancementProgress progress) { throw new UnsupportedOperationException(); }
	public void addChild(AdvancementWidget widget) { throw new UnsupportedOperationException(); }
	public void drawTooltip(DrawContext context, int originX, int originY, float alpha, int screenX, int screenY) { throw new UnsupportedOperationException(); }
	private void drawText(DrawContext context, List<OrderedText> lines, int x, int y, int color) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(int originX, int originY, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void addToTree() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public AdvancementWidget() {}
}
