package net.minecraft.client.gui.screen.advancement;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementDisplay;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.PlacedAdvancement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;

public class AdvancementTab {
	private static int PAGE_WIDTH;
	private static int PAGE_HEIGHT;
	private static int TILE_SIZE;
	private static int TILE_COLS;
	private static int TILE_ROWS;
	private static int CENTER_X;
	private static int CENTER_Y;
	private static int WIDGET_WIDTH;
	private static int WIDGET_HEIGHT;
	private static float ALPHA_FADE_IN;
	private static float ALPHA_FADE_OUT;
	private static float ALPHA_MAX_TOOLTIP;
	private MinecraftClient client;
	private AdvancementsScreen screen;
	private AdvancementTabType type;
	private int index;
	private PlacedAdvancement root;
	private AdvancementDisplay display;
	private ItemStack icon;
	private Text title;
	private AdvancementWidget rootWidget;
	private Map<AdvancementEntry, AdvancementWidget> widgets;
	private double originX;
	private double originY;
	private int minPanX;
	private int minPanY;
	private int maxPanX;
	private int maxPanY;
	private float alpha;
	private boolean initialized;
	public AdvancementTab(MinecraftClient client, AdvancementsScreen screen, AdvancementTabType type, int index, PlacedAdvancement root, AdvancementDisplay display) { throw new UnsupportedOperationException(); }
	public AdvancementTabType getType() { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public PlacedAdvancement getRoot() { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public AdvancementDisplay getDisplay() { throw new UnsupportedOperationException(); }
	public void drawBackground(DrawContext context, int x, int y, int mouseX, int mouseY, boolean selected) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawWidgetTooltip(DrawContext context, int mouseX, int mouseY, int x, int y) { throw new UnsupportedOperationException(); }
	public boolean isClickOnTab(int screenX, int screenY, double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public static AdvancementTab create(MinecraftClient client, AdvancementsScreen screen, int index, PlacedAdvancement root) { throw new UnsupportedOperationException(); }
	public void move(double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean canScrollHorizontally() { throw new UnsupportedOperationException(); }
	public boolean canScrollVertically() { throw new UnsupportedOperationException(); }
	public void addAdvancement(PlacedAdvancement advancement) { throw new UnsupportedOperationException(); }
	private void addWidget(AdvancementWidget widget, AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	public AdvancementWidget getWidget(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	public AdvancementsScreen getScreen() { throw new UnsupportedOperationException(); }
	public AdvancementTab() {}
}
