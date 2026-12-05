package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.render.model.json.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MultipartBlockModelDefinitionCreator implements BlockModelDefinitionCreator {
	private Block block;
	private List<Part> multiparts;
	public MultipartBlockModelDefinitionCreator(Block block) { throw new UnsupportedOperationException(); }
	public Block getBlock() { throw new UnsupportedOperationException(); }
	public static MultipartBlockModelDefinitionCreator create(Block block) { throw new UnsupportedOperationException(); }
	public MultipartBlockModelDefinitionCreator with(WeightedVariant part) { throw new UnsupportedOperationException(); }
	private void validate(MultipartModelCondition selector) { throw new UnsupportedOperationException(); }
	public MultipartBlockModelDefinitionCreator with(MultipartModelCondition condition, WeightedVariant part) { throw new UnsupportedOperationException(); }
	public MultipartBlockModelDefinitionCreator with(MultipartModelConditionBuilder conditionBuilder, WeightedVariant part) { throw new UnsupportedOperationException(); }
	public BlockModelDefinition createBlockModelDefinition() { throw new UnsupportedOperationException(); }
	record Part(Optional<MultipartModelCondition> condition, WeightedVariant variants) {
		public MultipartModelComponent toComponent() { throw new UnsupportedOperationException(); }
	}
	public MultipartBlockModelDefinitionCreator() {}
}
