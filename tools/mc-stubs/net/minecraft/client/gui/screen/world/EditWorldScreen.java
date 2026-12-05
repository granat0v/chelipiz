package net.minecraft.client.gui.screen.world;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.nbt.NbtCrashException;
import net.minecraft.nbt.NbtException;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringHelper;
import net.minecraft.util.Util;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.path.PathUtil;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.level.storage.LevelSummary;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EditWorldScreen extends Screen {
	private static Logger LOGGER;
	private static int BUTTON_WIDTH;
	private static int HALF_BUTTON_WIDTH;
	private static int BUTTON_SPACING;
	private static int TITLE_Y;
	private static Text ENTER_NAME_TEXT;
	private static Text RESET_ICON_TEXT;
	private static Text OPEN_FOLDER_TEXT;
	private static Text BACKUP_TEXT;
	private static Text BACKUP_FOLDER_TEXT;
	private static Text OPTIMIZE_TEXT;
	private static Text CONFIRM_TITLE_TEXT;
	private static Text CONFIRM_DESCRIPTION_TEXT;
	private static Text CONFIRM_PROCEED_TEXT;
	private static Text SAVE_TEXT;
	private DirectionalLayoutWidget layout;
	private BooleanConsumer callback;
	private LevelStorage.Session storageSession;
	private TextFieldWidget nameFieldWidget;
	public static EditWorldScreen create(MinecraftClient client, LevelStorage.Session session, BooleanConsumer callback) throws IOException { throw new UnsupportedOperationException(); }
	public EditWorldScreen(MinecraftClient client, LevelStorage.Session session, String levelName, BooleanConsumer callback) { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void commit(String levelName) { throw new UnsupportedOperationException(); }
	public static boolean backupLevel(LevelStorage.Session storageSession) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public EditWorldScreen() {}
}
