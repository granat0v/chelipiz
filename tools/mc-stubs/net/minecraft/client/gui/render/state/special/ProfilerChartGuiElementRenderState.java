package net.minecraft.client.gui.render.state.special;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.util.profiler.ProfilerTiming;
import org.jspecify.annotations.Nullable;
import java.util.List;

public record ProfilerChartGuiElementRenderState(List<ProfilerTiming> chartData, int x1, int y1, int x2, int y2, ScreenRect scissorArea, ScreenRect bounds) implements SpecialGuiElementRenderState {
	public float scale() { throw new UnsupportedOperationException(); }
}
