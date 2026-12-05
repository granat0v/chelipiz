package net.minecraft.entity.damage;

import com.mojang.serialization.Codec;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.StringIdentifiable;

public enum DamageEffects implements StringIdentifiable {
	HURT, THORNS, DROWNING, BURNING, POKING, FREEZING;
	DamageEffects() {}
	public static Codec<DamageEffects> CODEC;
	private String id;
	private SoundEvent sound;
	DamageEffects(String id, SoundEvent sound) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public SoundEvent getSound() { throw new UnsupportedOperationException(); }
}
