package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.JigsawBlock;
import net.minecraft.block.entity.JigsawBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.network.packet.c2s.play.JigsawGeneratingC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateJigsawC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class JigsawBlockScreen extends Screen {
	private static Text JOINT_LABEL_TEXT;
	private static Text POOL_TEXT;
	private static Text NAME_TEXT;
	private static Text TARGET_TEXT;
	private static Text FINAL_STATE_TEXT;
	private static Text PLACEMENT_PRIORITY_TEXT;
	private static Text PLACEMENT_PRIORITY_TOOLTIP;
	private static Text SELECTION_PRIORITY_TEXT;
	private static Text SELECTION_PRIORITY_TOOLTIP;
	private static int FIELD_WIDTH;
	private static int FIELD_HEIGHT;
	private static int PRIORITY_FIELD_WIDTH;
	private static int PRIORITY_FIELD_MAX_LENGTH;
	private static int FIELD_MAX_LENGTH;
	private static int FINAL_STATE_MAX_LENGTH;
	private static int MAX_GENERATION_DEPTH;
	private static int BUTTON_PRESS_PACKET_OFFSET;
	private static int TEXT_COLOR_LABEL;
	private JigsawBlockEntity jigsaw;
	private TextFieldWidget nameField;
	private TextFieldWidget targetField;
	private TextFieldWidget poolField;
	private TextFieldWidget finalStateField;
	private TextFieldWidget selectionPriorityField;
	private TextFieldWidget placementPriorityField;
	public int generationDepth;
	private boolean keepJigsaws;
	private CyclingButtonWidget<JigsawBlockEntity.Joint> jointRotationButton;
	private ButtonWidget doneButton;
	private ButtonWidget generateButton;
	private JigsawBlockEntity.Joint joint;
	public JigsawBlockScreen(JigsawBlockEntity jigsaw) { throw new UnsupportedOperationException(); }
	private void onDone() { throw new UnsupportedOperationException(); }
	private void onCancel() { throw new UnsupportedOperationException(); }
	private void updateServer() { throw new UnsupportedOperationException(); }
	private int parseInt(String value) { throw new UnsupportedOperationException(); }
	private void generate() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public static boolean isValidId(String id) { throw new UnsupportedOperationException(); }
	private void updateDoneButtonState() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public JigsawBlockScreen() {}
}
