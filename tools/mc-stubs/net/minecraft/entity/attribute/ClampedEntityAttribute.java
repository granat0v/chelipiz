package net.minecraft.entity.attribute;

import net.minecraft.util.math.MathHelper;

public class ClampedEntityAttribute extends EntityAttribute {
	private double minValue;
	private double maxValue;
	public ClampedEntityAttribute(String translationKey, double fallback, double minValue, double maxValue) { throw new UnsupportedOperationException(); }
	public double getMinValue() { throw new UnsupportedOperationException(); }
	public double getMaxValue() { throw new UnsupportedOperationException(); }
	public double clamp(double value) { throw new UnsupportedOperationException(); }
	public ClampedEntityAttribute() {}
}
