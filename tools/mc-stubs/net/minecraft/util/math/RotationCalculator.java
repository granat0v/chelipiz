package net.minecraft.util.math;

public class RotationCalculator {
	private int max;
	private int precision;
	private float rotationPerDegrees;
	private float degreesPerRotation;
	public RotationCalculator(int precision) { throw new UnsupportedOperationException(); }
	public boolean areRotationsParallel(int alpha, int beta) { throw new UnsupportedOperationException(); }
	public int toRotation(Direction direction) { throw new UnsupportedOperationException(); }
	public int toRotation(float degrees) { throw new UnsupportedOperationException(); }
	public int toClampedRotation(float degrees) { throw new UnsupportedOperationException(); }
	public float toDegrees(int rotation) { throw new UnsupportedOperationException(); }
	public float toWrappedDegrees(int rotation) { throw new UnsupportedOperationException(); }
	public int clamp(int rotationBits) { throw new UnsupportedOperationException(); }
	public int getMax() { throw new UnsupportedOperationException(); }
	public RotationCalculator() {}
}
