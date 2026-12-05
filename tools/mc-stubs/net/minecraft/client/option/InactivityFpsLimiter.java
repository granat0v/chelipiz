package net.minecraft.client.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Util;

public class InactivityFpsLimiter {
	private static int IN_GUI_FPS;
	private static int MINIMIZED_FPS;
	private static int AFK_STAGE_1_FPS;
	private static int AFK_STAGE_2_FPS;
	private static long AFK_STAGE_1_THRESHOLD;
	private static long AFK_STAGE_2_THRESHOLD;
	private GameOptions options;
	private MinecraftClient client;
	private int maxFps;
	private long lastInputTime;
	public InactivityFpsLimiter(GameOptions options, MinecraftClient client) { throw new UnsupportedOperationException(); }
	public int update() { throw new UnsupportedOperationException(); }
	public InactivityFpsLimiter.LimitReason getLimitReason() { throw new UnsupportedOperationException(); }
	public boolean shouldDisableProfilerTimeout() { throw new UnsupportedOperationException(); }
	public void setMaxFps(int maxFps) { throw new UnsupportedOperationException(); }
	public void onInput() { throw new UnsupportedOperationException(); }
	public static enum LimitReason {
		NONE, WINDOW_ICONIFIED, LONG_AFK, SHORT_AFK, OUT_OF_LEVEL_MENU;
	}
	public InactivityFpsLimiter() {}
}
