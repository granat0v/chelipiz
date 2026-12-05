package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class EndLightFlashManager {
	public static int FLASH_DURATION_TICKS;
	private static int INTERVAL;
	private static int MAX_START_TIME;
	private static int MIN_DURATION;
	private static int FLASH_INTERVAL_TICKS;
	private long currentWindow;
	private int startTime;
	private int duration;
	private float nextSkyFactor;
	private float lastSkyFactor;
	private float pitch;
	private float yaw;
	public void tick(long time) { throw new UnsupportedOperationException(); }
	private void update(long time) { throw new UnsupportedOperationException(); }
	private float calcSkyFactor(long time) { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public float getSkyFactor(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean shouldFlash() { throw new UnsupportedOperationException(); }
}
