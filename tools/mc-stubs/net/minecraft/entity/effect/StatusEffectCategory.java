package net.minecraft.entity.effect;

import net.minecraft.util.Formatting;

public enum StatusEffectCategory {
	BENEFICIAL, HARMFUL, NEUTRAL;
	StatusEffectCategory() {}
	private Formatting formatting;
	StatusEffectCategory(Formatting formatting) { throw new UnsupportedOperationException(); }
	public Formatting getFormatting() { throw new UnsupportedOperationException(); }
}
