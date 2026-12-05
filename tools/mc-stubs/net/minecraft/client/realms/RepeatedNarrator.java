package net.minecraft.client.realms;

import com.google.common.util.concurrent.RateLimiter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

public class RepeatedNarrator {
	private float permitsPerSecond;
	private AtomicReference<RepeatedNarrator.Parameters> params;
	public RepeatedNarrator(Duration interval) { throw new UnsupportedOperationException(); }
	public void narrate(NarratorManager narratorManager, Text text) { throw new UnsupportedOperationException(); }
	static class Parameters {
		public Text message;
		public RateLimiter rateLimiter;
		public Parameters(Text message, RateLimiter rateLimiter) { throw new UnsupportedOperationException(); }
		public Parameters() {}
	}
	public RepeatedNarrator() {}
}
