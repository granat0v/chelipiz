package net.minecraft.network.encoding;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class VelocityEncoding {
	private static int VELOCITY_BITS;
	private static int MAX_15_BIT_INT;
	private static double MAX_VELOCITY_VALUE;
	private static int SLOW_BITS;
	private static int SLOW_BIT_MASK;
	private static int FAST_MARKER_BIT;
	private static int X_SHIFT;
	private static int Y_SHIFT;
	private static int Z_SHIFT;
	public static double MAX_VELOCITY;
	public static double MIN_VELOCITY;
	public static boolean hasFastMarkerBit(int maxDirectionalVelocity) { throw new UnsupportedOperationException(); }
	public static Vec3d readVelocity(ByteBuf buf) { throw new UnsupportedOperationException(); }
	public static void writeVelocity(ByteBuf buf, Vec3d velocity) { throw new UnsupportedOperationException(); }
	private static double clampValue(double value) { throw new UnsupportedOperationException(); }
	private static long toLong(double value) { throw new UnsupportedOperationException(); }
	private static double fromLong(long value) { throw new UnsupportedOperationException(); }
}
