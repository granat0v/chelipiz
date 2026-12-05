package net.minecraft.advancement;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public class PlacedAdvancement {
	private AdvancementEntry advancementEntry;
	private PlacedAdvancement parent;
	private Set<PlacedAdvancement> children;
	public PlacedAdvancement(AdvancementEntry advancementEntry, PlacedAdvancement parent) { throw new UnsupportedOperationException(); }
	public Advancement getAdvancement() { throw new UnsupportedOperationException(); }
	public AdvancementEntry getAdvancementEntry() { throw new UnsupportedOperationException(); }
	public PlacedAdvancement getParent() { throw new UnsupportedOperationException(); }
	public PlacedAdvancement getRoot() { throw new UnsupportedOperationException(); }
	public static PlacedAdvancement findRoot(PlacedAdvancement advancement) { throw new UnsupportedOperationException(); }
	public Iterable<PlacedAdvancement> getChildren() { throw new UnsupportedOperationException(); }
	public void addChild(PlacedAdvancement advancement) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public PlacedAdvancement() {}
}
