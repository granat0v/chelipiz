package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.Sets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.BundleTooltipSubmenuHandler;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.client.gui.tooltip.TooltipSubmenuHandler;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector2i;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class HandledScreen<T> extends Screen implements ScreenHandlerProvider<T> {
	public static Identifier BACKGROUND_TEXTURE;
	private static Identifier SLOT_HIGHLIGHT_BACK_TEXTURE;
	private static Identifier SLOT_HIGHLIGHT_FRONT_TEXTURE;
	protected static int BACKGROUND_TEXTURE_SIZE;
	private static float LET_GO_ANIMATION_DURATION_MS;
	private static int TOUCH_DROP_DELAY_MS;
	private static int TITLE_COLOR;
	private static int HOTBAR_SIZE;
	private static int SWAP_HAND_BUTTON;
	private static int SLOT_ID_OUTSIDE;
	protected int backgroundWidth;
	protected int backgroundHeight;
	protected int titleX;
	protected int titleY;
	protected int playerInventoryTitleX;
	protected int playerInventoryTitleY;
	private List<TooltipSubmenuHandler> tooltipSubmenuHandlers;
	protected T handler;
	protected Text playerInventoryTitle;
	protected Slot focusedSlot;
	private Slot touchDragSlotStart;
	private Slot touchHoveredSlot;
	private Slot lastClickedSlot;
	private HandledScreen.LetGoTouchStack letGoTouchStack;
	protected int x;
	protected int y;
	private boolean touchIsRightClickDrag;
	private ItemStack touchDragStack;
	private long touchDropTimer;
	protected Set<Slot> cursorDragSlots;
	protected boolean cursorDragging;
	private int heldButtonType;
	private int heldButtonCode;
	private boolean cancelNextRelease;
	private int draggedStackRemainder;
	private boolean doubleClicking;
	private ItemStack quickMovingStack;
	public HandledScreen(T handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void addTooltipSubmenuHandler(TooltipSubmenuHandler handler) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderMain(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderCursorStack(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void renderLetGoTouchStack(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void drawSlots(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	private void drawSlotHighlightBack(DrawContext context) { throw new UnsupportedOperationException(); }
	private void drawSlotHighlightFront(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void drawMouseoverTooltip(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private boolean isItemTooltipSticky(ItemStack item) { throw new UnsupportedOperationException(); }
	protected List<Text> getTooltipFromItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void drawItem(DrawContext context, ItemStack stack, int drawX, int drawY, String amountText) { throw new UnsupportedOperationException(); }
	protected void drawForeground(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected abstract void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY);
	protected void drawSlot(DrawContext context, Slot slot, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void calculateOffset() { throw new UnsupportedOperationException(); }
	private Slot getSlotAt(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	private void onMouseClick(Click click) { throw new UnsupportedOperationException(); }
	protected boolean isClickOutsideBounds(double mouseX, double mouseY, int left, int top) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public void endTouchDrag() { throw new UnsupportedOperationException(); }
	private boolean isPointOverSlot(Slot slot, double pointX, double pointY) { throw new UnsupportedOperationException(); }
	protected boolean isPointWithinBounds(int boundsX, int boundsY, int width, int height, double pointX, double pointY) { throw new UnsupportedOperationException(); }
	private void resetTooltipSubmenus(Slot slot) { throw new UnsupportedOperationException(); }
	protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) { throw new UnsupportedOperationException(); }
	void onMouseClick(Slot slot, SlotActionType actionType) { throw new UnsupportedOperationException(); }
	protected void onSlotChangedState(int slotId, int handlerId, boolean newState) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	protected boolean handleHotbarKeyPressed(KeyInput keyInput) { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public final void tick() { throw new UnsupportedOperationException(); }
	protected void handledScreenTick() { throw new UnsupportedOperationException(); }
	public T getScreenHandler() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	record LetGoTouchStack(ItemStack item, Vector2i start, Vector2i end, long time) {
	}
	public HandledScreen() {}
}
