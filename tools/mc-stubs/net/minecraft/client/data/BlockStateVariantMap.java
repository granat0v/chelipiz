package net.minecraft.client.data;

import com.mojang.datafixers.util.Function3;
import com.mojang.datafixers.util.Function4;
import com.mojang.datafixers.util.Function5;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.json.ModelVariantOperator;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.state.property.Property;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Stream;

public abstract class BlockStateVariantMap<V> {
	private Map<PropertiesMap, V> variants;
	protected void register(PropertiesMap properties, V variant) { throw new UnsupportedOperationException(); }
	Map<PropertiesMap, V> getVariants() { throw new UnsupportedOperationException(); }
	private void validate() { throw new UnsupportedOperationException(); }
	abstract List<Property<?>> getProperties();
	public static <T1 extends Comparable<T1>>BlockStateVariantMap.SingleProperty<WeightedVariant, T1> models(Property<T1> property) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>>BlockStateVariantMap.DoubleProperty<WeightedVariant, T1, T2> models(Property<T1> property1, Property<T2> property2) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>, T3 extends Comparable<T3>>BlockStateVariantMap.TripleProperty<WeightedVariant, T1, T2, T3> models(Property<T1> property1, Property<T2> property2, Property<T3> property3) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>, T3 extends Comparable<T3>, T4 extends Comparable<T4>>BlockStateVariantMap.QuadrupleProperty<WeightedVariant, T1, T2, T3, T4> models(Property<T1> property1, Property<T2> property2, Property<T3> property3, Property<T4> property4) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>, T3 extends Comparable<T3>, T4 extends Comparable<T4>, T5 extends Comparable<T5>>BlockStateVariantMap.QuintupleProperty<WeightedVariant, T1, T2, T3, T4, T5> models(Property<T1> property1, Property<T2> property2, Property<T3> property3, Property<T4> property4, Property<T5> property5) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>>BlockStateVariantMap.SingleProperty<ModelVariantOperator, T1> operations(Property<T1> property) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>>BlockStateVariantMap.DoubleProperty<ModelVariantOperator, T1, T2> operations(Property<T1> property1, Property<T2> property2) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>, T3 extends Comparable<T3>>BlockStateVariantMap.TripleProperty<ModelVariantOperator, T1, T2, T3> operations(Property<T1> property1, Property<T2> property2, Property<T3> property3) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>, T3 extends Comparable<T3>, T4 extends Comparable<T4>>BlockStateVariantMap.QuadrupleProperty<ModelVariantOperator, T1, T2, T3, T4> operations(Property<T1> property1, Property<T2> property2, Property<T3> property3, Property<T4> property4) { throw new UnsupportedOperationException(); }
	public static <T1 extends Comparable<T1>, T2 extends Comparable<T2>, T3 extends Comparable<T3>, T4 extends Comparable<T4>, T5 extends Comparable<T5>>BlockStateVariantMap.QuintupleProperty<ModelVariantOperator, T1, T2, T3, T4, T5> operations(Property<T1> property1, Property<T2> property2, Property<T3> property3, Property<T4> property4, Property<T5> property5) { throw new UnsupportedOperationException(); }
	public static class DoubleProperty<V, T1, T2> extends BlockStateVariantMap<V> {
		private Property<T1> first;
		private Property<T2> second;
		public DoubleProperty(Property<T1> first, Property<T2> second) { throw new UnsupportedOperationException(); }
		public List<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap.DoubleProperty<V, T1, T2> register(T1 firstProperty, T2 secondProperty, V variant) { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap<V> generate(BiFunction<T1, T2, V> variantFactory) { throw new UnsupportedOperationException(); }
		public DoubleProperty() {}
	}
	public static class QuadrupleProperty<V, T1, T2, T3, T4> extends BlockStateVariantMap<V> {
		private Property<T1> first;
		private Property<T2> second;
		private Property<T3> third;
		private Property<T4> fourth;
		public QuadrupleProperty(Property<T1> first, Property<T2> second, Property<T3> third, Property<T4> fourth) { throw new UnsupportedOperationException(); }
		public List<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap.QuadrupleProperty<V, T1, T2, T3, T4> register(T1 firstProperty, T2 secondProperty, T3 thirdProperty, T4 fourthProperty, V variant) { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap<V> generate(Function4<T1, T2, T3, T4, V> variantFactory) { throw new UnsupportedOperationException(); }
		public QuadrupleProperty() {}
	}
	public static class QuintupleProperty<V, T1, T2, T3, T4, T5> extends BlockStateVariantMap<V> {
		private Property<T1> first;
		private Property<T2> second;
		private Property<T3> third;
		private Property<T4> fourth;
		private Property<T5> fifth;
		public QuintupleProperty(Property<T1> first, Property<T2> second, Property<T3> third, Property<T4> fourth, Property<T5> fifth) { throw new UnsupportedOperationException(); }
		public List<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap.QuintupleProperty<V, T1, T2, T3, T4, T5> register(T1 firstProperty, T2 secondProperty, T3 thirdProperty, T4 fourthProperty, T5 fifthProperty, V variant) { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap<V> generate(Function5<T1, T2, T3, T4, T5, V> variantFactory) { throw new UnsupportedOperationException(); }
		public QuintupleProperty() {}
	}
	public static class SingleProperty<V, T1> extends BlockStateVariantMap<V> {
		private Property<T1> property;
		public SingleProperty(Property<T1> property) { throw new UnsupportedOperationException(); }
		public List<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap.SingleProperty<V, T1> register(T1 property, V variant) { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap<V> generate(Function<T1, V> variantFactory) { throw new UnsupportedOperationException(); }
		public SingleProperty() {}
	}
	public static class TripleProperty<V, T1, T2, T3> extends BlockStateVariantMap<V> {
		private Property<T1> first;
		private Property<T2> second;
		private Property<T3> third;
		public TripleProperty(Property<T1> first, Property<T2> second, Property<T3> third) { throw new UnsupportedOperationException(); }
		public List<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap.TripleProperty<V, T1, T2, T3> register(T1 firstProperty, T2 secondProperty, T3 thirdProperty, V variant) { throw new UnsupportedOperationException(); }
		public BlockStateVariantMap<V> generate(Function3<T1, T2, T3, V> variantFactory) { throw new UnsupportedOperationException(); }
		public TripleProperty() {}
	}
}
