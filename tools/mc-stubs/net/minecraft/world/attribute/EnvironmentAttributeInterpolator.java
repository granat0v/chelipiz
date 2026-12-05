package net.minecraft.world.attribute;

import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.WeightedInterpolation;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Function;

public class EnvironmentAttributeInterpolator {
	private Map<EnvironmentAttribute<?>, Entry<?>> entries;
	private Function<EnvironmentAttribute<?>, Entry<?>> entryFactory;
	public World world;
	public Vec3d pos;
	public WeightedAttributeList pool;
	public void clear() { throw new UnsupportedOperationException(); }
	public void update(World world, Vec3d pos) { throw new UnsupportedOperationException(); }
	public <Value>Value get(EnvironmentAttribute<Value> attribute, float tickProgress) { throw new UnsupportedOperationException(); }
	class Entry<Value> {
		private Value last;
		private Value current;
		public Entry(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
		private Value compute(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
		public boolean update() { throw new UnsupportedOperationException(); }
		public Value get(EnvironmentAttribute<Value> attribute, float tickProgress) { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
}
