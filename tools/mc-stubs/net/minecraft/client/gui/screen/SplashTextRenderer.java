package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.resource.SplashTextResourceSupplier;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2f;

public class SplashTextRenderer {
	public static SplashTextRenderer MERRY_X_MAS;
	public static SplashTextRenderer HAPPY_NEW_YEAR;
	public static SplashTextRenderer OOOOO_O_O_OOOOO__SPOOKY;
	private static int TEXT_X;
	private static int TEXT_Y;
	private static float TEXT_ROTATION;
	private static float PULSE_AMPLITUDE;
	private static float PULSE_BASE;
	private static float SCALE_PADDING;
	private static float SCALE_FACTOR;
	private static long PULSE_PERIOD_MS;
	private Text text;
	public SplashTextRenderer(Text text) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int screenWidth, TextRenderer textRenderer, float alpha) { throw new UnsupportedOperationException(); }
	public SplashTextRenderer() {}
}
