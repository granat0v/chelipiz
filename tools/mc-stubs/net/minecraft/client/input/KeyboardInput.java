package net.minecraft.client.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public class KeyboardInput extends Input {
	private GameOptions settings;
	public KeyboardInput(GameOptions settings) { throw new UnsupportedOperationException(); }
	private static float getMovementMultiplier(boolean positive, boolean negative) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public KeyboardInput() {}
}
