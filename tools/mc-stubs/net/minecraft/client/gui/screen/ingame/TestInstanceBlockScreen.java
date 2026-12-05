package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.block.entity.TestInstanceBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.ScrollableTextWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.network.packet.c2s.play.TestInstanceBlockActionC2SPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.test.TestInstance;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class TestInstanceBlockScreen extends Screen {
	private static Text TEST_ID_TEXT;
	private static Text SIZE_TEXT;
	private static Text ENTITIES_TEXT;
	private static Text ROTATION_TEXT;
	private static int PADDING;
	private static int CONTENT_WIDTH;
	private static int FIELD_HEIGHT;
	private static int FIELD_MAX_LENGTH;
	private static int COORD_FIELD_MAX_LENGTH;
	private static int STATUS_LINES;
	private static int LINE_HEIGHT;
	private static int TEST_ID_FIELD_Y;
	private static int STATUS_WIDGET_Y;
	private static int SIZE_ROW_Y;
	private static int ACTION_BUTTON_ROW_Y;
	private static int DONE_CANCEL_ROW_Y;
	private static int LABEL_Y_OFFSET;
	private static int TITLE_Y;
	private static int TEST_ID_LABEL_Y;
	private static int MIN_SIZE;
	private static int MAX_SIZE;
	private static int TEXT_COLOR_LABEL;
	private static int TEXT_COLOR_WHITE;
	private TestInstanceBlockEntity testInstanceBlockEntity;
	private TextFieldWidget testIdTextField;
	private TextFieldWidget sizeXField;
	private TextFieldWidget sizeYField;
	private TextFieldWidget sizeZField;
	private ScrollableTextWidget statusWidget;
	private ButtonWidget saveButton;
	private ButtonWidget exportButton;
	private CyclingButtonWidget<Boolean> entitiesButton;
	private CyclingButtonWidget<BlockRotation> rotationButton;
	public TestInstanceBlockScreen(TestInstanceBlockEntity testInstanceBlockEntity) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private void refresh() { throw new UnsupportedOperationException(); }
	private static Text rotationAsText(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	private void setSize(Vec3i vec) { throw new UnsupportedOperationException(); }
	private int getX(int index, int total) { throw new UnsupportedOperationException(); }
	private static int getRoundedWidth(int total) { throw new UnsupportedOperationException(); }
	private static float getWidth(int total) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void refresh(boolean initial) { throw new UnsupportedOperationException(); }
	private void onDone() { throw new UnsupportedOperationException(); }
	private boolean executeAction(TestInstanceBlockActionC2SPacket.Action action) { throw new UnsupportedOperationException(); }
	public void handleStatus(Text status, Optional<Vec3i> size) { throw new UnsupportedOperationException(); }
	private void onCancel() { throw new UnsupportedOperationException(); }
	private static int parse(String value) { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public TestInstanceBlockScreen() {}
}
