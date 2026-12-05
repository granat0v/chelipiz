package net.minecraft.client.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public class Input {
	private static float FORWARD_THRESHOLD;
	public PlayerInput playerInput;
	protected Vec2f movementVector;
	public void tick() { throw new UnsupportedOperationException(); }
	public Vec2f getMovementInput() { throw new UnsupportedOperationException(); }
	public boolean hasForwardMovement() { throw new UnsupportedOperationException(); }
	public void jump() { throw new UnsupportedOperationException(); }
}
