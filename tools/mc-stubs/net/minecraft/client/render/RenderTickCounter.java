package net.minecraft.client.render;

import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface RenderTickCounter {
	public static final RenderTickCounter ZERO = null;
	public static final RenderTickCounter ONE = null;
	float getDynamicDeltaTicks();
	float getTickProgress(boolean ignoreFreeze);
	float getFixedDeltaTicks();
	public static class Constant implements RenderTickCounter {
		private float value;
		public Constant(float value) { throw new UnsupportedOperationException(); }
		public float getDynamicDeltaTicks() { throw new UnsupportedOperationException(); }
		public float getTickProgress(boolean ignoreFreeze) { throw new UnsupportedOperationException(); }
		public float getFixedDeltaTicks() { throw new UnsupportedOperationException(); }
		public Constant() {}
	}
	public static class Dynamic implements RenderTickCounter {
		private static float MAX_FIXED_DELTA_TICKS;
		private static float FIXED_DELTA_FALLBACK;
		private static float MILLIS_PER_SECOND;
		private float dynamicDeltaTicks;
		private float tickProgress;
		private float fixedDeltaTicks;
		private float tickProgressBeforePause;
		private long lastTimeMillis;
		private long timeMillis;
		private float tickTime;
		private FloatUnaryOperator targetMillisPerTick;
		private boolean paused;
		private boolean tickFrozen;
		public Dynamic(float tps, long timeMillis, FloatUnaryOperator targetMillisPerTick) { throw new UnsupportedOperationException(); }
		public int beginRenderTick(long timeMillis, boolean tick) { throw new UnsupportedOperationException(); }
		private int beginRenderTick(long timeMillis) { throw new UnsupportedOperationException(); }
		private void setTimeMillis(long timeMillis) { throw new UnsupportedOperationException(); }
		public void tick(boolean paused) { throw new UnsupportedOperationException(); }
		private void tickPaused() { throw new UnsupportedOperationException(); }
		private void tickUnpaused() { throw new UnsupportedOperationException(); }
		public void setTickFrozen(boolean tickFrozen) { throw new UnsupportedOperationException(); }
		public float getDynamicDeltaTicks() { throw new UnsupportedOperationException(); }
		public float getTickProgress(boolean ignoreFreeze) { throw new UnsupportedOperationException(); }
		public float getFixedDeltaTicks() { throw new UnsupportedOperationException(); }
		public Dynamic() {}
	}
}
