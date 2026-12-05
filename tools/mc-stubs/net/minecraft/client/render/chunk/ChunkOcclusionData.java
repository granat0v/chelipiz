package net.minecraft.client.render.chunk;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Direction;
import java.util.BitSet;
import java.util.Locale;
import java.util.Set;

public class ChunkOcclusionData {
	private static int DIRECTION_COUNT;
	private BitSet visibility;
	public void addOpenEdgeFaces(Set<Direction> faces) { throw new UnsupportedOperationException(); }
	public void setVisibleThrough(Direction from, Direction to, boolean visible) { throw new UnsupportedOperationException(); }
	public void fill(boolean visible) { throw new UnsupportedOperationException(); }
	public boolean isVisibleThrough(Direction from, Direction to) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
