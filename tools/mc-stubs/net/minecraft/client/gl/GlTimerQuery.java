package net.minecraft.client.gl;

import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.ARBTimerQuery;
import org.lwjgl.opengl.GL32C;
import java.util.OptionalLong;

public class GlTimerQuery implements GpuQuery {
	private static int GL_QUERY_RESULT_AVAILABLE;
	private static int GL_QUERY_RESULT;
	private int id;
	private boolean closed;
	private OptionalLong value;
	public GlTimerQuery(int id) { throw new UnsupportedOperationException(); }
	public OptionalLong getValue() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public GlTimerQuery() {}
}
