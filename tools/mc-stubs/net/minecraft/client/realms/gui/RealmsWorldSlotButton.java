package net.minecraft.client.realms.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.RealmsSlot;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.realms.util.RealmsTextureManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;

public class RealmsWorldSlotButton extends ButtonWidget {
	private static Identifier SLOT_FRAME;
	public static Identifier EMPTY_FRAME;
	public static Identifier PANORAMA_0;
	public static Identifier PANORAMA_2;
	public static Identifier PANORAMA_3;
	private static net.minecraft.text.Text MINIGAME_TOOLTIP;
	private static net.minecraft.text.Text TOOLTIP;
	static net.minecraft.text.Text MINIGAME_SLOT_NAME;
	private static int MAX_DISPLAYED_SLOT_NAME_LENGTH;
	private static String ELLIPSIS;
	private static int MINIGAME_SLOT_INDEX;
	private static long NO_IMAGE_ID;
	private static int COLOR_INACTIVE;
	private static int COLOR_ACTIVE_DIM;
	private static int COLOR_WHITE;
	private int slotIndex;
	private RealmsWorldSlotButton.State state;
	public RealmsWorldSlotButton(int x, int y, int width, int height, int slotIndex, RealmsServer server, ButtonWidget.PressAction onPress) { throw new UnsupportedOperationException(); }
	public RealmsWorldSlotButton.State getState() { throw new UnsupportedOperationException(); }
	public RealmsWorldSlotButton.State setServer(RealmsServer server) { throw new UnsupportedOperationException(); }
	private void updateTooltip(RealmsWorldSlotButton.State buttonState, String minigameName) { throw new UnsupportedOperationException(); }
	static RealmsWorldSlotButton.Action getAction(boolean isActive, boolean isEmpty, boolean isExpired) { throw new UnsupportedOperationException(); }
	public boolean isInteractable() { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private Identifier resolveTexture() { throw new UnsupportedOperationException(); }
	private void drawFrame(DrawContext context, int x, int y, boolean hovered) { throw new UnsupportedOperationException(); }
	private void drawHardcoreIcon(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	private void drawSlotName(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	private void drawVersionText(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public enum Action {
		NOTHING, SWITCH_SLOT;
	}
	public static class State {
		public String slotName;
		public String version;
		public RealmsServer.Compatibility compatibility;
		public long imageId;
		public String image;
		public boolean empty;
		public boolean minigame;
		public RealmsWorldSlotButton.Action action;
		public boolean hardcore;
		public boolean active;
		public State(RealmsServer server, int slot) { throw new UnsupportedOperationException(); }
		public State() {}
	}
	public RealmsWorldSlotButton() {}
}
