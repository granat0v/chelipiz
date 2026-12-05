package net.minecraft.client.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.util.math.Direction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class WorldBorderRenderState implements FabricRenderState {
	public double minX;
	public double maxX;
	public double minZ;
	public double maxZ;
	public int tint;
	public double alpha;
	public List<WorldBorderRenderState.Distance> nearestBorder(double x, double z) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public record Distance(Direction direction, double value) {
	}
}
