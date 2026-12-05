package net.minecraft.client.gl;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.OptionalLong;

public class GlTimer {
	private CommandEncoder encoder;
	private GpuQuery query;
	public static GlTimer getInstance() { throw new UnsupportedOperationException(); }
	public boolean isRunning() { throw new UnsupportedOperationException(); }
	public void beginProfile() { throw new UnsupportedOperationException(); }
	public Query endProfile() { throw new UnsupportedOperationException(); }
	static class InstanceHolder {
		static GlTimer INSTANCE;
		public InstanceHolder() { throw new UnsupportedOperationException(); }
	}
	public static class Query {
		private static long MISSING;
		private static long CLOSED;
		private GpuQuery query;
		private long result;
		public Query(GpuQuery query) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public boolean isResultAvailable() { throw new UnsupportedOperationException(); }
		public long queryResult() { throw new UnsupportedOperationException(); }
		public Query() {}
	}
}
