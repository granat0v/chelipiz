package net.minecraft.entity;

public interface JumpingMount extends Mount {
	public static final int MAX_JUMP_STRENGTH = 0;
	public static final float MIN_JUMP_POWER = 0f;
	public static final float JUMP_POWER_RANGE = 0f;
	void setJumpStrength(int strength);
	boolean canJump();
	void startJumping(int height);
	void stopJumping();
	default int getJumpCooldown() { throw new UnsupportedOperationException(); }
	default float clampJumpStrength(int strength) { throw new UnsupportedOperationException(); }
}
