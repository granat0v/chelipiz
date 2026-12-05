package net.minecraft.world.debug.gizmo;

import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GizmoCollectorImpl implements GizmoCollector {
	private List<Entry> gizmos;
	private List<Entry> pendingGizmos;
	public VisibilityConfigurable collect(Gizmo gizmo) { throw new UnsupportedOperationException(); }
	public List<Entry> extractGizmos() { throw new UnsupportedOperationException(); }
	public List<Entry> getGizmos() { throw new UnsupportedOperationException(); }
	public void add(Collection<Entry> incoming) { throw new UnsupportedOperationException(); }
	public static class Entry implements VisibilityConfigurable {
		private Gizmo gizmo;
		private boolean ignoreOcclusion;
		private long creationTime;
		private long removalTime;
		private boolean fadeOut;
		public Entry(Gizmo gizmo) { throw new UnsupportedOperationException(); }
		public VisibilityConfigurable ignoreOcclusion() { throw new UnsupportedOperationException(); }
		public VisibilityConfigurable withLifespan(int lifespan) { throw new UnsupportedOperationException(); }
		public VisibilityConfigurable fadeOut() { throw new UnsupportedOperationException(); }
		public float getOpacity(long time) { throw new UnsupportedOperationException(); }
		public boolean ignoresOcclusion() { throw new UnsupportedOperationException(); }
		public long getRemovalTime() { throw new UnsupportedOperationException(); }
		public Gizmo getGizmo() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
}
