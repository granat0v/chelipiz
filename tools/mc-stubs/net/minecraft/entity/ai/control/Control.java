package net.minecraft.entity.ai.control;

import net.minecraft.util.math.MathHelper;

public interface Control {
	default float changeAngle(float start, float end, float maxChange) { throw new UnsupportedOperationException(); }
}
