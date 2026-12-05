package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.model.json.BlockModelDefinition;
import net.minecraft.client.render.model.json.ModelVariantOperator;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.state.property.Property;
import java.util.*;
import java.util.stream.Stream;

public class VariantsBlockModelDefinitionCreator implements BlockModelDefinitionCreator {
	private Block block;
	private List<VariantsBlockModelDefinitionCreator.Entry> variants;
	private Set<Property<?>> definedProperties;
	public VariantsBlockModelDefinitionCreator(Block block, List<VariantsBlockModelDefinitionCreator.Entry> variants, Set<Property<?>> definedProperties) { throw new UnsupportedOperationException(); }
	static Set<Property<?>> validateAndAddProperties(Set<Property<?>> definedProperties, Block block, BlockStateVariantMap<?> variantMap) { throw new UnsupportedOperationException(); }
	public VariantsBlockModelDefinitionCreator apply(BlockStateVariantMap<ModelVariantOperator> operators) { throw new UnsupportedOperationException(); }
	public VariantsBlockModelDefinitionCreator apply(ModelVariantOperator operator) { throw new UnsupportedOperationException(); }
	public BlockModelDefinition createBlockModelDefinition() { throw new UnsupportedOperationException(); }
	public Block getBlock() { throw new UnsupportedOperationException(); }
	public static Empty of(Block block) { throw new UnsupportedOperationException(); }
	public static VariantsBlockModelDefinitionCreator of(Block block, WeightedVariant model) { throw new UnsupportedOperationException(); }
	public static class Empty {
		private Block block;
		public Empty(Block block) { throw new UnsupportedOperationException(); }
		public VariantsBlockModelDefinitionCreator with(BlockStateVariantMap<WeightedVariant> variantMap) { throw new UnsupportedOperationException(); }
		public Empty() {}
	}
	record Entry(PropertiesMap properties, WeightedVariant variant) {
		public Stream<Entry> apply(BlockStateVariantMap<ModelVariantOperator> operatorMap) { throw new UnsupportedOperationException(); }
		public Stream<Entry> apply(ModelVariantOperator operator) { throw new UnsupportedOperationException(); }
	}
	public VariantsBlockModelDefinitionCreator() {}
}
