package net.minecraft.entity.damage;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum DeathMessageType implements StringIdentifiable {
	DEFAULT, FALL_VARIANTS, INTENTIONAL_GAME_DESIGN;
	DeathMessageType() {}
	public static Codec<DeathMessageType> CODEC;
	private String id;
	DeathMessageType(String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
