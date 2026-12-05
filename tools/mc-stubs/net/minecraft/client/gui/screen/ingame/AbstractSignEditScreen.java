package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.WoodType;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.entity.SignText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.render.block.entity.AbstractSignBlockEntityRenderer;
import net.minecraft.client.util.SelectionManager;
import net.minecraft.network.packet.c2s.play.UpdateSignC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import java.util.stream.IntStream;

public abstract class AbstractSignEditScreen extends Screen {
	private static int SIGN_LINES;
	private static int DONE_BUTTON_Y_OFFSET;
	private static int DONE_BUTTON_WIDTH;
	private static int DONE_BUTTON_HEIGHT;
	private static int TITLE_Y;
	private static int CURSOR_BLINK_PERIOD;
	protected SignBlockEntity blockEntity;
	private SignText text;
	private String[] messages;
	private boolean front;
	protected WoodType signType;
	private int ticksSinceOpened;
	private int currentRow;
	private SelectionManager selectionManager;
	public AbstractSignEditScreen(SignBlockEntity blockEntity, boolean front, boolean filtered) { throw new UnsupportedOperationException(); }
	public AbstractSignEditScreen(SignBlockEntity blockEntity, boolean front, boolean filtered, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean canEdit() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	protected abstract void renderSignBackground(DrawContext context);
	protected abstract Vector3f getTextScale();
	protected abstract float getYOffset();
	private void renderSign(DrawContext context) { throw new UnsupportedOperationException(); }
	private void renderSignText(DrawContext context) { throw new UnsupportedOperationException(); }
	private void setCurrentRowMessage(String message) { throw new UnsupportedOperationException(); }
	private void finishEditing() { throw new UnsupportedOperationException(); }
	public AbstractSignEditScreen() {}
}
