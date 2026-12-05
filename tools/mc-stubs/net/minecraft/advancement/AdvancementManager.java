package net.minecraft.advancement;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class AdvancementManager {
	private static Logger LOGGER;
	private Map<Identifier, PlacedAdvancement> advancements;
	private Set<PlacedAdvancement> roots;
	private Set<PlacedAdvancement> dependents;
	private Listener listener;
	private void remove(PlacedAdvancement advancement) { throw new UnsupportedOperationException(); }
	public void removeAll(Set<Identifier> ids) { throw new UnsupportedOperationException(); }
	public void addAll(Collection<AdvancementEntry> entries) { throw new UnsupportedOperationException(); }
	private boolean tryAdd(AdvancementEntry entry) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public Iterable<PlacedAdvancement> getRoots() { throw new UnsupportedOperationException(); }
	public Collection<PlacedAdvancement> getAdvancements() { throw new UnsupportedOperationException(); }
	public PlacedAdvancement get(Identifier id) { throw new UnsupportedOperationException(); }
	public PlacedAdvancement get(AdvancementEntry entry) { throw new UnsupportedOperationException(); }
	public void setListener(Listener listener) { throw new UnsupportedOperationException(); }
	public interface Listener {
		void onRootAdded(PlacedAdvancement root);
		void onRootRemoved(PlacedAdvancement root);
		void onDependentAdded(PlacedAdvancement dependent);
		void onDependentRemoved(PlacedAdvancement dependent);
		void onClear();
	}
}
