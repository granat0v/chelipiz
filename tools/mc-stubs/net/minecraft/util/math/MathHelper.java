package net.minecraft.util.math;

import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import org.apache.commons.lang3.math.Fraction;
import org.apache.commons.lang3.math.NumberUtils;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import java.util.Locale;
import java.util.UUID;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

public class MathHelper {
	private static long FLOAT_EXPONENT_MASK;
	private static long HALF_PI_RADIANS_SINE_TABLE_INDEX;
	private static long DOUBLE_SIGN_MASK;
	private static long LONG_SIGN_BIT;
	public static float PI;
	public static float HALF_PI;
	public static float TAU;
	public static float RADIANS_PER_DEGREE;
	public static float DEGREES_PER_RADIAN;
	public static float EPSILON;
	public static float SQUARE_ROOT_OF_TWO;
	public static Vector3f Y_AXIS;
	public static Vector3f X_AXIS;
	public static Vector3f Z_AXIS;
	private static int SINE_TABLE_SIZE;
	private static int SINE_TABLE_MASK;
	private static int COSINE_TABLE_OFFSET;
	private static double DEGREES_TO_SINE_TABLE_INDEX;
	private static float[] SINE_TABLE;
	private static Random RANDOM;
	private static int[] MULTIPLY_DE_BRUIJN_BIT_POSITION;
	private static double ARCSINE_MACLAURIN_3;
	private static int ARCSINE_TABLE_BITS;
	private static int ARCSINE_TABLE_LENGTH;
	private static double ROUNDER_256THS;
	private static double[] ARCSINE_TABLE;
	private static double[] COSINE_OF_ARCSINE_TABLE;
	public static float sin(double value) { throw new UnsupportedOperationException(); }
	public static float cos(double value) { throw new UnsupportedOperationException(); }
	public static float sqrt(float value) { throw new UnsupportedOperationException(); }
	public static int floor(float value) { throw new UnsupportedOperationException(); }
	public static int floor(double value) { throw new UnsupportedOperationException(); }
	public static long lfloor(double value) { throw new UnsupportedOperationException(); }
	public static float abs(float value) { throw new UnsupportedOperationException(); }
	public static int abs(int value) { throw new UnsupportedOperationException(); }
	public static int ceil(float value) { throw new UnsupportedOperationException(); }
	public static int ceil(double value) { throw new UnsupportedOperationException(); }
	public static long ceilLong(double value) { throw new UnsupportedOperationException(); }
	public static int clamp(int value, int min, int max) { throw new UnsupportedOperationException(); }
	public static long clamp(long value, long min, long max) { throw new UnsupportedOperationException(); }
	public static float clamp(float value, float min, float max) { throw new UnsupportedOperationException(); }
	public static double clamp(double value, double min, double max) { throw new UnsupportedOperationException(); }
	public static double clampedLerp(double delta, double start, double end) { throw new UnsupportedOperationException(); }
	public static float clampedLerp(float delta, float start, float end) { throw new UnsupportedOperationException(); }
	public static int chebyshevDistance(int i, int j) { throw new UnsupportedOperationException(); }
	public static float chebyshevDistanceF(float f, float g) { throw new UnsupportedOperationException(); }
	public static double absMax(double a, double b) { throw new UnsupportedOperationException(); }
	public static int chebyshevDistanceBetween(int i, int j, int k, int l) { throw new UnsupportedOperationException(); }
	public static int floorDiv(int dividend, int divisor) { throw new UnsupportedOperationException(); }
	public static int nextInt(Random random, int min, int max) { throw new UnsupportedOperationException(); }
	public static float nextFloat(Random random, float min, float max) { throw new UnsupportedOperationException(); }
	public static double nextDouble(Random random, double min, double max) { throw new UnsupportedOperationException(); }
	public static boolean approximatelyEquals(float a, float b) { throw new UnsupportedOperationException(); }
	public static boolean approximatelyEquals(double a, double b) { throw new UnsupportedOperationException(); }
	public static int floorMod(int dividend, int divisor) { throw new UnsupportedOperationException(); }
	public static float floorMod(float dividend, float divisor) { throw new UnsupportedOperationException(); }
	public static double floorMod(double dividend, double divisor) { throw new UnsupportedOperationException(); }
	public static boolean isMultipleOf(int a, int b) { throw new UnsupportedOperationException(); }
	public static byte packDegrees(float degrees) { throw new UnsupportedOperationException(); }
	public static float unpackDegrees(byte packedDegrees) { throw new UnsupportedOperationException(); }
	public static int wrapDegrees(int degrees) { throw new UnsupportedOperationException(); }
	public static float wrapDegrees(long degrees) { throw new UnsupportedOperationException(); }
	public static float wrapDegrees(float degrees) { throw new UnsupportedOperationException(); }
	public static double wrapDegrees(double degrees) { throw new UnsupportedOperationException(); }
	public static float subtractAngles(float start, float end) { throw new UnsupportedOperationException(); }
	public static float angleBetween(float first, float second) { throw new UnsupportedOperationException(); }
	public static float clampAngle(float value, float mean, float delta) { throw new UnsupportedOperationException(); }
	public static float stepTowards(float from, float to, float step) { throw new UnsupportedOperationException(); }
	public static float stepUnwrappedAngleTowards(float from, float to, float step) { throw new UnsupportedOperationException(); }
	public static int parseInt(String string, int fallback) { throw new UnsupportedOperationException(); }
	public static int smallestEncompassingPowerOfTwo(int value) { throw new UnsupportedOperationException(); }
	public static int smallestEncompassingSquareSideLength(int value) { throw new UnsupportedOperationException(); }
	public static boolean isPowerOfTwo(int value) { throw new UnsupportedOperationException(); }
	public static int ceilLog2(int value) { throw new UnsupportedOperationException(); }
	public static int floorLog2(int value) { throw new UnsupportedOperationException(); }
	public static float fractionalPart(float value) { throw new UnsupportedOperationException(); }
	public static double fractionalPart(double value) { throw new UnsupportedOperationException(); }
	public static long hashCode(Vec3i vec) { throw new UnsupportedOperationException(); }
	public static long hashCode(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static UUID randomUuid(Random random) { throw new UnsupportedOperationException(); }
	public static UUID randomUuid() { throw new UnsupportedOperationException(); }
	public static double getLerpProgress(double value, double start, double end) { throw new UnsupportedOperationException(); }
	public static float getLerpProgress(float value, float start, float end) { throw new UnsupportedOperationException(); }
	public static boolean intersectsRay(Vec3d origin, Vec3d direction, Box box) { throw new UnsupportedOperationException(); }
	public static double atan2(double y, double x) { throw new UnsupportedOperationException(); }
	public static float inverseSqrt(float x) { throw new UnsupportedOperationException(); }
	public static double inverseSqrt(double x) { throw new UnsupportedOperationException(); }
	public static double fastInverseSqrt(double x) { throw new UnsupportedOperationException(); }
	public static float fastInverseCbrt(float x) { throw new UnsupportedOperationException(); }
	public static int hsvToRgb(float hue, float saturation, float value) { throw new UnsupportedOperationException(); }
	public static int hsvToArgb(float hue, float saturation, float value, int alpha) { throw new UnsupportedOperationException(); }
	public static int idealHash(int value) { throw new UnsupportedOperationException(); }
	public static int binarySearch(int min, int max, IntPredicate predicate) { throw new UnsupportedOperationException(); }
	public static int lerp(float delta, int start, int end) { throw new UnsupportedOperationException(); }
	public static int lerpPositive(float delta, int start, int end) { throw new UnsupportedOperationException(); }
	public static float lerp(float delta, float start, float end) { throw new UnsupportedOperationException(); }
	public static Vec3d lerp(double delta, Vec3d start, Vec3d end) { throw new UnsupportedOperationException(); }
	public static double lerp(double delta, double start, double end) { throw new UnsupportedOperationException(); }
	public static double lerp2(double deltaX, double deltaY, double x0y0, double x1y0, double x0y1, double x1y1) { throw new UnsupportedOperationException(); }
	public static double lerp3(double deltaX, double deltaY, double deltaZ, double x0y0z0, double x1y0z0, double x0y1z0, double x1y1z0, double x0y0z1, double x1y0z1, double x0y1z1, double x1y1z1) { throw new UnsupportedOperationException(); }
	public static float catmullRom(float delta, float p0, float p1, float p2, float p3) { throw new UnsupportedOperationException(); }
	public static double perlinFade(double value) { throw new UnsupportedOperationException(); }
	public static double perlinFadeDerivative(double value) { throw new UnsupportedOperationException(); }
	public static int sign(double value) { throw new UnsupportedOperationException(); }
	public static float lerpAngleDegrees(float delta, float start, float end) { throw new UnsupportedOperationException(); }
	public static double lerpAngleDegrees(double delta, double start, double end) { throw new UnsupportedOperationException(); }
	public static float lerpAngleRadians(float delta, float start, float end) { throw new UnsupportedOperationException(); }
	public static float wrap(float value, float maxDeviation) { throw new UnsupportedOperationException(); }
	public static float square(float n) { throw new UnsupportedOperationException(); }
	public static float cube(float n) { throw new UnsupportedOperationException(); }
	public static double square(double n) { throw new UnsupportedOperationException(); }
	public static int square(int n) { throw new UnsupportedOperationException(); }
	public static long square(long n) { throw new UnsupportedOperationException(); }
	public static double clampedMap(double value, double oldStart, double oldEnd, double newStart, double newEnd) { throw new UnsupportedOperationException(); }
	public static float clampedMap(float value, float oldStart, float oldEnd, float newStart, float newEnd) { throw new UnsupportedOperationException(); }
	public static double map(double value, double oldStart, double oldEnd, double newStart, double newEnd) { throw new UnsupportedOperationException(); }
	public static float map(float value, float oldStart, float oldEnd, float newStart, float newEnd) { throw new UnsupportedOperationException(); }
	public static double addNoise(double d) { throw new UnsupportedOperationException(); }
	public static int roundUpToMultiple(int value, int divisor) { throw new UnsupportedOperationException(); }
	public static int ceilDiv(int a, int b) { throw new UnsupportedOperationException(); }
	public static int nextBetween(Random random, int min, int max) { throw new UnsupportedOperationException(); }
	public static float nextBetween(Random random, float min, float max) { throw new UnsupportedOperationException(); }
	public static float nextGaussian(Random random, float mean, float deviation) { throw new UnsupportedOperationException(); }
	public static double squaredHypot(double a, double b) { throw new UnsupportedOperationException(); }
	public static double hypot(double a, double b) { throw new UnsupportedOperationException(); }
	public static float hypot(float a, float b) { throw new UnsupportedOperationException(); }
	public static double squaredMagnitude(double a, double b, double c) { throw new UnsupportedOperationException(); }
	public static double magnitude(double a, double b, double c) { throw new UnsupportedOperationException(); }
	public static float magnitude(float a, float b, float c) { throw new UnsupportedOperationException(); }
	public static int roundDownToMultiple(double a, int b) { throw new UnsupportedOperationException(); }
	public static IntStream stream(int seed, int lowerBound, int upperBound) { throw new UnsupportedOperationException(); }
	public static IntStream stream(int seed, int lowerBound, int upperBound, int steps) { throw new UnsupportedOperationException(); }
	public static Quaternionf rotateAround(Vector3f axis, Quaternionf rotation, Quaternionf result) { throw new UnsupportedOperationException(); }
	public static int multiplyFraction(Fraction fraction, int multiplier) { throw new UnsupportedOperationException(); }
}
