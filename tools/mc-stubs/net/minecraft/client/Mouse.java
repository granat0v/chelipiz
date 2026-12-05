package net.minecraft.client;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.navigation.GuiNavigationType;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.input.Scroller;
import net.minecraft.client.input.SystemKeycodes;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.util.GlfwUtil;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Smoother;
import org.joml.Vector2i;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFWDropCallback;
import org.slf4j.Logger;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Mouse {
	private static Logger LOGGER;
	public static long DOUBLE_CLICK_INTERVAL_MS;
	private static double DEBUG_CURSOR_Y_OFFSET;
	private static double SENSITIVITY_BASE;
	private static double SENSITIVITY_OFFSET;
	private static double SPYGLASS_SENSITIVITY_FACTOR;
	private static float MAX_FLY_SPEED;
	private static float FLY_SPEED_SCROLL_STEP;
	private MinecraftClient client;
	private boolean leftButtonClicked;
	private boolean middleButtonClicked;
	private boolean rightButtonClicked;
	private double x;
	private double y;
	private MouseClickTime lastMouseClick;
	protected int lastMouseButton;
	private int controlLeftClicks;
	private MouseInput activeButton;
	private boolean hasResolutionChanged;
	private int touchHoldTime;
	private double glfwTime;
	private Smoother cursorXSmoother;
	private Smoother cursorYSmoother;
	private double cursorDeltaX;
	private double cursorDeltaY;
	private Scroller scroller;
	private double lastTickTime;
	private boolean cursorLocked;
	public Mouse(MinecraftClient client) { throw new UnsupportedOperationException(); }
	private void onMouseButton(long window, MouseInput input, int action) { throw new UnsupportedOperationException(); }
	private MouseInput modifyMouseInput(MouseInput input, boolean pressed) { throw new UnsupportedOperationException(); }
	public void addCrashReportSection(CrashReportSection section, Window window) { throw new UnsupportedOperationException(); }
	private void onMouseScroll(long window, double horizontal, double vertical) { throw new UnsupportedOperationException(); }
	private void onFilesDropped(long window, List<Path> paths, int invalidFilesCount) { throw new UnsupportedOperationException(); }
	public void setup(Window window) { throw new UnsupportedOperationException(); }
	private void onCursorPos(long window, double newX, double newY) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static double scaleX(Window window, double rawX) { throw new UnsupportedOperationException(); }
	public double getScaledX(Window window) { throw new UnsupportedOperationException(); }
	public static double scaleY(Window window, double rawY) { throw new UnsupportedOperationException(); }
	public double getScaledY(Window window) { throw new UnsupportedOperationException(); }
	private void updateMouse(double timeDelta) { throw new UnsupportedOperationException(); }
	public boolean wasLeftButtonClicked() { throw new UnsupportedOperationException(); }
	public boolean wasMiddleButtonClicked() { throw new UnsupportedOperationException(); }
	public boolean wasRightButtonClicked() { throw new UnsupportedOperationException(); }
	public double getX() { throw new UnsupportedOperationException(); }
	public double getY() { throw new UnsupportedOperationException(); }
	public void onResolutionChanged() { throw new UnsupportedOperationException(); }
	public boolean isCursorLocked() { throw new UnsupportedOperationException(); }
	public void lockCursor() { throw new UnsupportedOperationException(); }
	public void unlockCursor() { throw new UnsupportedOperationException(); }
	public void setResolutionChanged() { throw new UnsupportedOperationException(); }
	public void drawScaledPos(TextRenderer textRenderer, DrawContext context) { throw new UnsupportedOperationException(); }
	record MouseClickTime(long time, Screen screen) {
	}
	public Mouse() {}
}
