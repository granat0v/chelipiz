package net.minecraft.entity.boss.dragon;

import net.minecraft.util.math.MathHelper;
import java.util.Arrays;

public class EnderDragonFrameTracker {
	public static int FRAME_BUFFER_SIZE;
	private static int FRAME_BUFFER_MASK;
	private Frame[] frames;
	private int currentIndex;
	public EnderDragonFrameTracker() { throw new UnsupportedOperationException(); }
	public void copyFrom(EnderDragonFrameTracker other) { throw new UnsupportedOperationException(); }
	public void tick(double y, float yaw) { throw new UnsupportedOperationException(); }
	public Frame getFrame(int age) { throw new UnsupportedOperationException(); }
	public Frame getLerpedFrame(int age, float tickProgress) { throw new UnsupportedOperationException(); }
	public record Frame(double y, float yRot) {
	}
}
