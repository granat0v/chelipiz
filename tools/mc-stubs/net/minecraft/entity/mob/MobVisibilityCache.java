package net.minecraft.entity.mob;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.entity.Entity;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;

public class MobVisibilityCache {
	private MobEntity owner;
	private IntSet visibleEntities;
	private IntSet invisibleEntities;
	public MobVisibilityCache(MobEntity owner) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public boolean canSee(Entity entity) { throw new UnsupportedOperationException(); }
	public MobVisibilityCache() {}
}
