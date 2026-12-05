package net.minecraft.client.render.model.json;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import java.util.List;
import java.util.function.Predicate;

public record MultipartModelCombinedCondition(MultipartModelCombinedCondition.LogicalOperator operation, List<MultipartModelCondition> terms) implements MultipartModelCondition {
	public <O, S extends State<O, S>>Predicate<S> instantiate(StateManager<O, S> stateManager) { throw new UnsupportedOperationException(); }
	public static enum LogicalOperator implements StringIdentifiable {
		AND, OR;
		LogicalOperator() {}
		public static Codec<MultipartModelCombinedCondition.LogicalOperator> CODEC;
		private String name;
		LogicalOperator(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public <V>Predicate<V> apply(List<Predicate<V>> conditions) { throw new UnsupportedOperationException(); }
	}
}
