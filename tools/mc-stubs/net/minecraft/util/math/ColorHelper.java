package net.minecraft.util.math;

import net.minecraft.util.Util;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class ColorHelper {
	private static int LINEAR_TO_SRGB_LUT_LENGTH;
	private static int RGB_CHANNEL_MASK;
	private static short[] SRGB_TO_LINEAR;
	private static byte[] LINEAR_TO_SRGB;
	private static float computeSrgbToLinear(float srgb) { throw new UnsupportedOperationException(); }
	private static float computeLinearToSrgb(float linear) { throw new UnsupportedOperationException(); }
	public static float srgbToLinear(int srgb) { throw new UnsupportedOperationException(); }
	public static int linearToSrgb(float linear) { throw new UnsupportedOperationException(); }
	public static int interpolate(int a, int b, int c, int d) { throw new UnsupportedOperationException(); }
	private static int averageSrgbIntensities(int a, int b, int c, int d) { throw new UnsupportedOperationException(); }
	public static int getAlpha(int argb) { throw new UnsupportedOperationException(); }
	public static int getRed(int argb) { throw new UnsupportedOperationException(); }
	public static int getGreen(int argb) { throw new UnsupportedOperationException(); }
	public static int getBlue(int argb) { throw new UnsupportedOperationException(); }
	public static int getArgb(int alpha, int red, int green, int blue) { throw new UnsupportedOperationException(); }
	public static int getArgb(int red, int green, int blue) { throw new UnsupportedOperationException(); }
	public static int getArgb(Vec3d rgb) { throw new UnsupportedOperationException(); }
	public static int mix(int first, int second) { throw new UnsupportedOperationException(); }
	public static int add(int a, int b) { throw new UnsupportedOperationException(); }
	public static int subtract(int a, int b) { throw new UnsupportedOperationException(); }
	public static int scaleAlpha(int argb, float scale) { throw new UnsupportedOperationException(); }
	public static int scaleRgb(int argb, float scale) { throw new UnsupportedOperationException(); }
	public static int scaleRgb(int argb, float redScale, float greenScale, float blueScale) { throw new UnsupportedOperationException(); }
	public static int scaleRgb(int argb, int scale) { throw new UnsupportedOperationException(); }
	public static int grayscale(int argb) { throw new UnsupportedOperationException(); }
	public static int alphaBlend(int a, int b) { throw new UnsupportedOperationException(); }
	private static int blend(int blendedAlpha, int alpha, int a, int b) { throw new UnsupportedOperationException(); }
	public static int lerp(float delta, int start, int end) { throw new UnsupportedOperationException(); }
	public static int lerpLinear(float delta, int start, int end) { throw new UnsupportedOperationException(); }
	public static int fullAlpha(int argb) { throw new UnsupportedOperationException(); }
	public static int zeroAlpha(int argb) { throw new UnsupportedOperationException(); }
	public static int withAlpha(int alpha, int rgb) { throw new UnsupportedOperationException(); }
	public static int withAlpha(float alpha, int color) { throw new UnsupportedOperationException(); }
	public static int getWhite(float alpha) { throw new UnsupportedOperationException(); }
	public static int whiteWithAlpha(int alpha) { throw new UnsupportedOperationException(); }
	public static int toAlpha(float alpha) { throw new UnsupportedOperationException(); }
	public static int toAlpha(int alpha) { throw new UnsupportedOperationException(); }
	public static int fromFloats(float alpha, float red, float green, float blue) { throw new UnsupportedOperationException(); }
	public static Vector3f toRgbVector(int rgb) { throw new UnsupportedOperationException(); }
	public static Vector4f toRgbaVector(int argb) { throw new UnsupportedOperationException(); }
	public static int average(int first, int second) { throw new UnsupportedOperationException(); }
	public static int channelFromFloat(float value) { throw new UnsupportedOperationException(); }
	public static float getAlphaFloat(int argb) { throw new UnsupportedOperationException(); }
	public static float getRedFloat(int argb) { throw new UnsupportedOperationException(); }
	public static float getGreenFloat(int argb) { throw new UnsupportedOperationException(); }
	public static float getBlueFloat(int argb) { throw new UnsupportedOperationException(); }
	private static float floatFromChannel(int channel) { throw new UnsupportedOperationException(); }
	public static int toAbgr(int argb) { throw new UnsupportedOperationException(); }
	public static int fromAbgr(int abgr) { throw new UnsupportedOperationException(); }
	public static int withBrightness(int argb, float brightness) { throw new UnsupportedOperationException(); }
	private static float computeHue(int red, int green, int blue, int maxChannel, float chroma) { throw new UnsupportedOperationException(); }
}
