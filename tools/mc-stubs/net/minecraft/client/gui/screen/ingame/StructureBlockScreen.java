package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.StructureBlockBlockEntity;
import net.minecraft.block.enums.StructureBlockMode;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.network.packet.c2s.play.UpdateStructureBlockC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class StructureBlockScreen extends Screen {
	private static Text STRUCTURE_NAME_TEXT;
	private static Text POSITION_TEXT;
	private static Text SIZE_TEXT;
	private static Text INTEGRITY_TEXT;
	private static Text CUSTOM_DATA_TEXT;
	private static Text INCLUDE_ENTITIES_TEXT;
	private static Text STRICT_TEXT;
	private static Text DETECT_SIZE_TEXT;
	private static Text SHOW_AIR_TEXT;
	private static Text SHOW_BOUNDING_BOX_TEXT;
	private static ImmutableList<StructureBlockMode> MODES;
	private static ImmutableList<StructureBlockMode> MODES_EXCEPT_DATA;
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int BUTTON_ROW_Y;
	private static int SMALL_BUTTON_WIDTH;
	private static int SMALL_BUTTON_HEIGHT;
	private static int RIGHT_BUTTON_X_OFFSET;
	private static int MODE_BUTTON_Y;
	private static int DETECT_BUTTON_Y;
	private static int ENTITIES_BUTTON_Y;
	private static int SHOW_AIR_BUTTON_Y;
	private static int ROTATION_BUTTON_WIDTH;
	private static int NAME_FIELD_WIDTH;
	private static int COORD_FIELD_WIDTH;
	private static int NAME_FIELD_MAX_LENGTH;
	private static int COORD_FIELD_MAX_LENGTH;
	private static int SEED_FIELD_MAX_LENGTH;
	private static int METADATA_FIELD_WIDTH;
	private static int TEXT_COLOR_LABEL;
	private static int TEXT_COLOR_WHITE;
	private static float DEFAULT_INTEGRITY;
	private StructureBlockBlockEntity structureBlock;
	private BlockMirror mirror;
	private BlockRotation rotation;
	private StructureBlockMode mode;
	private boolean ignoreEntities;
	private boolean strict;
	private boolean showAir;
	private boolean showBoundingBox;
	private TextFieldWidget inputName;
	private TextFieldWidget inputPosX;
	private TextFieldWidget inputPosY;
	private TextFieldWidget inputPosZ;
	private TextFieldWidget inputSizeX;
	private TextFieldWidget inputSizeY;
	private TextFieldWidget inputSizeZ;
	private TextFieldWidget inputIntegrity;
	private TextFieldWidget inputSeed;
	private TextFieldWidget inputMetadata;
	private ButtonWidget buttonSave;
	private ButtonWidget buttonLoad;
	private ButtonWidget buttonRotate0;
	private ButtonWidget buttonRotate90;
	private ButtonWidget buttonRotate180;
	private ButtonWidget buttonRotate270;
	private ButtonWidget buttonDetect;
	private CyclingButtonWidget<Boolean> ignoreEntitiesButton;
	private CyclingButtonWidget<Boolean> strictButton;
	private CyclingButtonWidget<BlockMirror> mirrorButton;
	private CyclingButtonWidget<Boolean> showAirButton;
	private CyclingButtonWidget<Boolean> showBoundingBoxButton;
	private DecimalFormat decimalFormat;
	public StructureBlockScreen(StructureBlockBlockEntity structureBlock) { throw new UnsupportedOperationException(); }
	private void done() { throw new UnsupportedOperationException(); }
	private void cancel() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	private void updateRotationButton() { throw new UnsupportedOperationException(); }
	private void updateWidgets(StructureBlockMode currentMode) { throw new UnsupportedOperationException(); }
	private boolean updateStructureBlock(StructureBlockBlockEntity.Action action) { throw new UnsupportedOperationException(); }
	private long parseLong(String value) { throw new UnsupportedOperationException(); }
	private float parseFloat(String value) { throw new UnsupportedOperationException(); }
	private int parseInt(String value) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public StructureBlockScreen() {}
}
