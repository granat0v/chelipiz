package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.TestBlockEntity;
import net.minecraft.block.enums.TestBlockMode;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.network.packet.c2s.play.SetTestBlockC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class TestBlockScreen extends Screen {
	private static List<TestBlockMode> MODES;
	private static Text TITLE_TEXT;
	private static Text MESSAGE_TEXT;
	private static int FIELD_WIDTH;
	private static int FIELD_HEIGHT;
	private static int FIELD_MAX_LENGTH;
	private static int FIELD_Y;
	private static int MODE_BUTTON_Y;
	private static int BUTTON_ROW_Y;
	private static int BUTTON_WIDTH;
	private static int SMALL_BUTTON_WIDTH;
	private static int TEXT_COLOR_LABEL;
	private static int TEXT_COLOR_WHITE;
	private BlockPos pos;
	private TestBlockMode mode;
	private String message;
	private TextFieldWidget textField;
	public TestBlockScreen(TestBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	private void onDone() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void onCancel() { throw new UnsupportedOperationException(); }
	private void setMode(TestBlockMode newMode) { throw new UnsupportedOperationException(); }
	public TestBlockScreen() {}
}
