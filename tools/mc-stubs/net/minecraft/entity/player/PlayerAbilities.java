package net.minecraft.entity.player;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class PlayerAbilities {
	private static float DEFAULT_FLY_SPEED;
	private static float DEFAULT_WALK_SPEED;
	public boolean invulnerable;
	public boolean flying;
	public boolean allowFlying;
	public boolean creativeMode;
	public boolean allowModifyWorld;
	private float flySpeed;
	private float walkSpeed;
	public float getFlySpeed() { throw new UnsupportedOperationException(); }
	public void setFlySpeed(float flySpeed) { throw new UnsupportedOperationException(); }
	public float getWalkSpeed() { throw new UnsupportedOperationException(); }
	public void setWalkSpeed(float walkSpeed) { throw new UnsupportedOperationException(); }
	public Packed pack() { throw new UnsupportedOperationException(); }
	public void unpack(Packed packed) { throw new UnsupportedOperationException(); }
	public record Packed(boolean invulnerable, boolean flying, boolean mayFly, boolean instabuild, boolean mayBuild, float flyingSpeed, float walkingSpeed) {
		public static Codec<Packed> CODEC;
	}
}
