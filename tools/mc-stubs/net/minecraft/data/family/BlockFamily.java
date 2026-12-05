package net.minecraft.data.family;

import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.util.StringHelper;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;

public class BlockFamily {
	private Block baseBlock;
	public Map<Variant, Block> variants;
	public boolean generateModels;
	public boolean generateRecipes;
	public String group;
	public String unlockCriterionName;
	public BlockFamily(Block baseBlock) { throw new UnsupportedOperationException(); }
	public Block getBaseBlock() { throw new UnsupportedOperationException(); }
	public Map<Variant, Block> getVariants() { throw new UnsupportedOperationException(); }
	public Block getVariant(Variant variant) { throw new UnsupportedOperationException(); }
	public boolean shouldGenerateModels() { throw new UnsupportedOperationException(); }
	public boolean shouldGenerateRecipes() { throw new UnsupportedOperationException(); }
	public Optional<String> getGroup() { throw new UnsupportedOperationException(); }
	public Optional<String> getUnlockCriterionName() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private BlockFamily family;
		public Builder(Block baseBlock) { throw new UnsupportedOperationException(); }
		public BlockFamily build() { throw new UnsupportedOperationException(); }
		public Builder button(Block block) { throw new UnsupportedOperationException(); }
		public Builder chiseled(Block block) { throw new UnsupportedOperationException(); }
		public Builder mosaic(Block block) { throw new UnsupportedOperationException(); }
		public Builder cracked(Block block) { throw new UnsupportedOperationException(); }
		public Builder cut(Block block) { throw new UnsupportedOperationException(); }
		public Builder door(Block block) { throw new UnsupportedOperationException(); }
		public Builder customFence(Block block) { throw new UnsupportedOperationException(); }
		public Builder fence(Block block) { throw new UnsupportedOperationException(); }
		public Builder customFenceGate(Block block) { throw new UnsupportedOperationException(); }
		public Builder fenceGate(Block block) { throw new UnsupportedOperationException(); }
		public Builder sign(Block block, Block wallBlock) { throw new UnsupportedOperationException(); }
		public Builder slab(Block block) { throw new UnsupportedOperationException(); }
		public Builder stairs(Block block) { throw new UnsupportedOperationException(); }
		public Builder pressurePlate(Block block) { throw new UnsupportedOperationException(); }
		public Builder polished(Block block) { throw new UnsupportedOperationException(); }
		public Builder trapdoor(Block block) { throw new UnsupportedOperationException(); }
		public Builder wall(Block block) { throw new UnsupportedOperationException(); }
		public Builder noGenerateModels() { throw new UnsupportedOperationException(); }
		public Builder noGenerateRecipes() { throw new UnsupportedOperationException(); }
		public Builder group(String group) { throw new UnsupportedOperationException(); }
		public Builder unlockCriterionName(String unlockCriterionName) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public enum Variant {
		BUTTON, CHISELED, CRACKED, CUT, DOOR, CUSTOM_FENCE, FENCE, CUSTOM_FENCE_GATE, FENCE_GATE, MOSAIC, SIGN, SLAB, STAIRS, PRESSURE_PLATE, POLISHED, TRAPDOOR, WALL, WALL_SIGN;
		Variant() {}
		private String name;
		Variant(String name) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
	}
	public BlockFamily() {}
}
