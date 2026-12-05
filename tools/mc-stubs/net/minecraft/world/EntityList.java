package net.minecraft.world;

import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import net.minecraft.entity.Entity;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public class EntityList {
	private Int2ObjectMap<Entity> entities;
	private Int2ObjectMap<Entity> temp;
	private Int2ObjectMap<Entity> iterating;
	private void ensureSafe() { throw new UnsupportedOperationException(); }
	public void add(Entity entity) { throw new UnsupportedOperationException(); }
	public void remove(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean has(Entity entity) { throw new UnsupportedOperationException(); }
	public void forEach(Consumer<Entity> action) { throw new UnsupportedOperationException(); }
}
