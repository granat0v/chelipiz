package net.minecraft.recipe.book;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import java.util.function.UnaryOperator;

public final class RecipeBookOptions {
	public static PacketCodec<PacketByteBuf, RecipeBookOptions> PACKET_CODEC;
	public static MapCodec<RecipeBookOptions> CODEC;
	private CategoryOption crafting;
	private CategoryOption furnace;
	private CategoryOption blastFurnace;
	private CategoryOption smoker;
	public RecipeBookOptions() { throw new UnsupportedOperationException(); }
	public RecipeBookOptions(CategoryOption crafting, CategoryOption furnace, CategoryOption blastFurnace, CategoryOption smoker) { throw new UnsupportedOperationException(); }
	public CategoryOption getOption(RecipeBookType type) { throw new UnsupportedOperationException(); }
	private void apply(RecipeBookType type, UnaryOperator<CategoryOption> modifier) { throw new UnsupportedOperationException(); }
	public boolean isGuiOpen(RecipeBookType category) { throw new UnsupportedOperationException(); }
	public void setGuiOpen(RecipeBookType category, boolean open) { throw new UnsupportedOperationException(); }
	public boolean isFilteringCraftable(RecipeBookType category) { throw new UnsupportedOperationException(); }
	public void setFilteringCraftable(RecipeBookType category, boolean filtering) { throw new UnsupportedOperationException(); }
	public RecipeBookOptions copy() { throw new UnsupportedOperationException(); }
	public void copyFrom(RecipeBookOptions other) { throw new UnsupportedOperationException(); }
	public record CategoryOption(boolean guiOpen, boolean filteringCraftable) {
		public static CategoryOption DEFAULT;
		public static MapCodec<CategoryOption> CRAFTING;
		public static MapCodec<CategoryOption> FURNACE;
		public static MapCodec<CategoryOption> BLAST_FURNACE;
		public static MapCodec<CategoryOption> SMOKER;
		public static PacketCodec<ByteBuf, CategoryOption> PACKET_CODEC;
		public String toString() { throw new UnsupportedOperationException(); }
		public CategoryOption withGuiOpen(boolean open) { throw new UnsupportedOperationException(); }
		public CategoryOption withFilteringCraftable(boolean filtering) { throw new UnsupportedOperationException(); }
		private static MapCodec<CategoryOption> createCodec(String guiOpenField, String filteringCraftableField) { throw new UnsupportedOperationException(); }
	}
}
