package net.minecraft.client.gui.screen.advancement;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.advancement.PlacedAdvancement;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientAdvancementManager;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.c2s.play.AdvancementTabC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class AdvancementsScreen extends Screen implements ClientAdvancementManager.Listener {
	private static Identifier WINDOW_TEXTURE;
	public static int WINDOW_WIDTH;
	public static int WINDOW_HEIGHT;
	private static int PAGE_OFFSET_X;
	private static int PAGE_OFFSET_Y;
	public static int PAGE_WIDTH;
	public static int PAGE_HEIGHT;
	private static int TITLE_OFFSET_X;
	private static int TITLE_OFFSET_Y;
	private static int TEXTURE_WIDTH;
	private static int TEXTURE_HEIGHT;
	public static int TAB_PADDING;
	public static int TAB_HEIGHT;
	public static int ICON_WIDTH;
	public static int ICON_PADDING;
	private static double SCROLL_SPEED;
	private static Text SAD_LABEL_TEXT;
	private static Text EMPTY_TEXT;
	private static Text ADVANCEMENTS_TEXT;
	private ThreePartsLayoutWidget layout;
	private Screen parent;
	private ClientAdvancementManager advancementHandler;
	private Map<AdvancementEntry, AdvancementTab> tabs;
	private AdvancementTab selectedTab;
	private boolean movingTab;
	public AdvancementsScreen(ClientAdvancementManager advancementHandler) { throw new UnsupportedOperationException(); }
	public AdvancementsScreen(ClientAdvancementManager advancementHandler, Screen parent) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	private void drawAdvancementTree(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public void drawWindow(DrawContext context, int x, int y, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void drawWidgetTooltip(DrawContext context, int mouseX, int mouseY, int x, int y) { throw new UnsupportedOperationException(); }
	public void onRootAdded(PlacedAdvancement root) { throw new UnsupportedOperationException(); }
	public void onRootRemoved(PlacedAdvancement root) { throw new UnsupportedOperationException(); }
	public void onDependentAdded(PlacedAdvancement dependent) { throw new UnsupportedOperationException(); }
	public void onDependentRemoved(PlacedAdvancement dependent) { throw new UnsupportedOperationException(); }
	public void setProgress(PlacedAdvancement advancement, AdvancementProgress progress) { throw new UnsupportedOperationException(); }
	public void selectTab(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	public void onClear() { throw new UnsupportedOperationException(); }
	public AdvancementWidget getAdvancementWidget(PlacedAdvancement advancement) { throw new UnsupportedOperationException(); }
	private AdvancementTab getTab(PlacedAdvancement advancement) { throw new UnsupportedOperationException(); }
	public AdvancementsScreen() {}
}
