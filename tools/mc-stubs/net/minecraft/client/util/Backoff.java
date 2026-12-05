package net.minecraft.client.util;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;

public interface Backoff {
	public static final Backoff ONE_CYCLE = null;
	long success();
	long fail();
	static Backoff exponential(int maxSkippableCycles) { throw new UnsupportedOperationException(); }
}
