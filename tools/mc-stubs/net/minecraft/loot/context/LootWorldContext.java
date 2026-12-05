package net.minecraft.loot.context;

import com.google.common.collect.Maps;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.context.ContextParameterMap;
import net.minecraft.util.context.ContextType;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Consumer;

public class LootWorldContext {
	private ServerWorld world;
	private ContextParameterMap parameters;
	private Map<Identifier, LootWorldContext.DynamicDrop> dynamicDrops;
	private float luck;
	public LootWorldContext(ServerWorld world, ContextParameterMap parameters, Map<Identifier, LootWorldContext.DynamicDrop> dynamicDrops, float luck) { throw new UnsupportedOperationException(); }
	public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
	public ContextParameterMap getParameters() { throw new UnsupportedOperationException(); }
	public void addDynamicDrops(Identifier id, Consumer<ItemStack> lootConsumer) { throw new UnsupportedOperationException(); }
	public float getLuck() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ServerWorld world;
		private ContextParameterMap.Builder parameters;
		private Map<Identifier, LootWorldContext.DynamicDrop> dynamicDrops;
		private float luck;
		public Builder(ServerWorld world) { throw new UnsupportedOperationException(); }
		public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
		public <T>LootWorldContext.Builder add(ContextParameter<T> parameter, T value) { throw new UnsupportedOperationException(); }
		public <T>LootWorldContext.Builder addOptional(ContextParameter<T> parameter, T value) { throw new UnsupportedOperationException(); }
		public <T>T get(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
		public <T>T getOptional(ContextParameter<T> parameter) { throw new UnsupportedOperationException(); }
		public LootWorldContext.Builder addDynamicDrop(Identifier id, LootWorldContext.DynamicDrop dynamicDrop) { throw new UnsupportedOperationException(); }
		public LootWorldContext.Builder luck(float luck) { throw new UnsupportedOperationException(); }
		public LootWorldContext build(ContextType contextType) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface DynamicDrop {
		void add(Consumer<ItemStack> lootConsumer);
	}
	public LootWorldContext() {}
}
