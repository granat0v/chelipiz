package net.minecraft.client.gui.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.render.state.special.ProfilerChartGuiElementRenderState;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.ProfilerTiming;
import org.joml.Matrix4f;

public class ProfilerChartGuiElementRenderer extends SpecialGuiElementRenderer<ProfilerChartGuiElementRenderState> {
	private static float CHART_Y_OFFSET;
	private static float CHART_RADIUS;
	private static float CHART_DEPTH;
	private static float CHART_Y_SCALE;
	private static double FULL_CIRCLE_RADIANS;
	private static double PERCENT_TO_RADIANS;
	private static int SECTOR_SUBDIVISIONS_BASE;
	public ProfilerChartGuiElementRenderer(VertexConsumerProvider.Immediate immediate) { throw new UnsupportedOperationException(); }
	public Class<ProfilerChartGuiElementRenderState> getElementClass() { throw new UnsupportedOperationException(); }
	protected void render(ProfilerChartGuiElementRenderState state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	private void renderSectorFan(Matrix4f matrix, ProfilerTiming timing, int subdivisions, int color, double angleOffset) { throw new UnsupportedOperationException(); }
	private void renderSectorSides(Matrix4f matrix, ProfilerTiming timing, int subdivisions, int sideColor, double angleOffset) { throw new UnsupportedOperationException(); }
	private static float sectorAngle(double offset, double percentage, int step, int subdivisions) { throw new UnsupportedOperationException(); }
	protected float getYOffset(int height, int windowScaleFactor) { throw new UnsupportedOperationException(); }
	protected String getName() { throw new UnsupportedOperationException(); }
	public ProfilerChartGuiElementRenderer() {}
}
