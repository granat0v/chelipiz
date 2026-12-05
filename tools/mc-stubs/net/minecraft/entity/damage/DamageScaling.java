package net.minecraft.entity.damage;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum DamageScaling implements StringIdentifiable {
	NEVER, WHEN_CAUSED_BY_LIVING_NON_PLAYER, ALWAYS;
	DamageScaling() {}
	public static Codec<DamageScaling> CODEC;
	private String id;
	DamageScaling(String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
