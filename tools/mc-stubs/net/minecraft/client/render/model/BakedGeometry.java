package net.minecraft.client.render.model;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multimap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;

public class BakedGeometry {
	public static BakedGeometry EMPTY;
	private List<BakedQuad> allQuads;
	private List<BakedQuad> sidelessQuads;
	private List<BakedQuad> northQuads;
	private List<BakedQuad> southQuads;
	private List<BakedQuad> eastQuads;
	private List<BakedQuad> westQuads;
	private List<BakedQuad> upQuads;
	private List<BakedQuad> downQuads;
	public BakedGeometry(List<BakedQuad> allQuads, List<BakedQuad> sidelessQuads, List<BakedQuad> northQuads, List<BakedQuad> southQuads, List<BakedQuad> eastQuads, List<BakedQuad> westQuads, List<BakedQuad> upQuads, List<BakedQuad> downQuads) { throw new UnsupportedOperationException(); }
	public List<BakedQuad> getQuads(Direction side) { throw new UnsupportedOperationException(); }
	public List<BakedQuad> getAllQuads() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableList.Builder<BakedQuad> sidelessQuads;
		private Multimap<Direction, BakedQuad> sidedQuads;
		public BakedGeometry.Builder add(Direction side, BakedQuad quad) { throw new UnsupportedOperationException(); }
		public BakedGeometry.Builder add(BakedQuad quad) { throw new UnsupportedOperationException(); }
		private static BakedGeometry buildFromList(List<BakedQuad> quads, int sidelessCount, int northCount, int southCount, int eastCount, int westCount, int upCount, int downCount) { throw new UnsupportedOperationException(); }
		public BakedGeometry build() { throw new UnsupportedOperationException(); }
	}
	public BakedGeometry() {}
}
