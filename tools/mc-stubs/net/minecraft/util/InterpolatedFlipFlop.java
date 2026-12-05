package net.minecraft.util;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.attribute.timeline.EasingType;

public class InterpolatedFlipFlop {
	private int frames;
	private EasingType smoothingFunction;
	private int current;
	private int previous;
	public InterpolatedFlipFlop(int frames, EasingType smoothingFunction) { throw new UnsupportedOperationException(); }
	public InterpolatedFlipFlop(int frames) { throw new UnsupportedOperationException(); }
	public void tick(boolean active) { throw new UnsupportedOperationException(); }
	public float getValue(float tickProgress) { throw new UnsupportedOperationException(); }
	public InterpolatedFlipFlop() {}
}
