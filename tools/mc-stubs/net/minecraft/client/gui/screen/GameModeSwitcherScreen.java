package net.minecraft.client.gui.screen;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ChangeGameModeC2SPacket;
import net.minecraft.server.command.GameModeCommand;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.world.GameMode;
import java.util.List;

public class GameModeSwitcherScreen extends Screen {
	static Identifier SLOT_TEXTURE;
	static Identifier SELECTION_TEXTURE;
	private static Identifier TEXTURE;
	private static int TEXTURE_WIDTH;
	private static int TEXTURE_HEIGHT;
	private static int BUTTON_SIZE;
	private static int BUTTON_STRIDE;
	private static int BUTTON_GAP;
	private static int ICON_OFFSET;
	private static int UI_WIDTH;
	private static int LABEL_Y_OFFSET;
	private static int HINT_Y_OFFSET;
	private static int BG_X_OFFSET;
	private static int BG_Y_OFFSET;
	private static int BG_WIDTH;
	private static int BG_HEIGHT;
	private GameModeSelection currentGameMode;
	private GameModeSelection gameMode;
	private int lastMouseX;
	private int lastMouseY;
	private boolean mouseUsedForSelection;
	private List<ButtonWidget> gameModeButtons;
	public GameModeSwitcherScreen() { throw new UnsupportedOperationException(); }
	private GameMode getPreviousGameMode() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void apply() { throw new UnsupportedOperationException(); }
	private static void apply(MinecraftClient client, GameModeSelection selection) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean keyReleased(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public static class ButtonWidget extends ClickableWidget {
		public GameModeSelection gameMode;
		private boolean selected;
		public ButtonWidget(GameModeSelection gameMode, int x, int y) { throw new UnsupportedOperationException(); }
		public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
		public boolean isSelected() { throw new UnsupportedOperationException(); }
		public void setSelected(boolean selected) { throw new UnsupportedOperationException(); }
		private void drawBackground(DrawContext context) { throw new UnsupportedOperationException(); }
		private void drawSelectionBox(DrawContext context) { throw new UnsupportedOperationException(); }
		public ButtonWidget() {}
	}
	enum GameModeSelection {
		CREATIVE, SURVIVAL, ADVENTURE, SPECTATOR;
		GameModeSelection() {}
		static GameModeSelection[] VALUES;
		private static int ICON_SIZE;
		public Text text;
		public GameMode gameMode;
		private ItemStack icon;
		GameModeSelection(Text text, GameMode gameMode, ItemStack icon) { throw new UnsupportedOperationException(); }
		void renderIcon(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
		GameModeSelection next() { throw new UnsupportedOperationException(); }
		static GameModeSelection of(GameMode gameMode) { throw new UnsupportedOperationException(); }
	}
}
