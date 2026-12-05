package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public class TexturedModel {
	public static TexturedModel.Factory CUBE_ALL;
	public static TexturedModel.Factory CUBE_ALL_INNER_FACES;
	public static TexturedModel.Factory CUBE_MIRRORED_ALL;
	public static TexturedModel.Factory CUBE_COLUMN;
	public static TexturedModel.Factory CUBE_COLUMN_HORIZONTAL;
	public static TexturedModel.Factory CUBE_BOTTOM_TOP;
	public static TexturedModel.Factory CUBE_TOP;
	public static TexturedModel.Factory ORIENTABLE;
	public static TexturedModel.Factory ORIENTABLE_WITH_BOTTOM;
	public static TexturedModel.Factory CARPET;
	public static TexturedModel.Factory MOSSY_CARPET_SIDE;
	public static TexturedModel.Factory FLOWERBED_1;
	public static TexturedModel.Factory FLOWERBED_2;
	public static TexturedModel.Factory FLOWERBED_3;
	public static TexturedModel.Factory FLOWERBED_4;
	public static TexturedModel.Factory TEMPLATE_LEAF_LITTER_1;
	public static TexturedModel.Factory TEMPLATE_LEAF_LITTER_2;
	public static TexturedModel.Factory TEMPLATE_LEAF_LITTER_3;
	public static TexturedModel.Factory TEMPLATE_LEAF_LITTER_4;
	public static TexturedModel.Factory TEMPLATE_GLAZED_TERRACOTTA;
	public static TexturedModel.Factory CORAL_FAN;
	public static TexturedModel.Factory TEMPLATE_ANVIL;
	public static TexturedModel.Factory LEAVES;
	public static TexturedModel.Factory TEMPLATE_LANTERN;
	public static TexturedModel.Factory TEMPLATE_HANGING_LANTERN;
	public static TexturedModel.Factory TEMPLATE_CHAIN;
	public static TexturedModel.Factory TEMPLATE_SEAGRASS;
	public static TexturedModel.Factory END_FOR_TOP_CUBE_COLUMN;
	public static TexturedModel.Factory END_FOR_TOP_CUBE_COLUMN_HORIZONTAL;
	public static TexturedModel.Factory SIDE_TOP_BOTTOM_WALL;
	public static TexturedModel.Factory SIDE_END_WALL;
	private TextureMap textures;
	private Model model;
	public TexturedModel(TextureMap textures, Model model) { throw new UnsupportedOperationException(); }
	public Model getModel() { throw new UnsupportedOperationException(); }
	public TextureMap getTextures() { throw new UnsupportedOperationException(); }
	public TexturedModel textures(Consumer<TextureMap> texturesConsumer) { throw new UnsupportedOperationException(); }
	public Identifier upload(Block block, BiConsumer<Identifier, ModelSupplier> writer) { throw new UnsupportedOperationException(); }
	public Identifier upload(Block block, String suffix, BiConsumer<Identifier, ModelSupplier> writer) { throw new UnsupportedOperationException(); }
	public static TexturedModel.Factory makeFactory(Function<Block, TextureMap> texturesGetter, Model model) { throw new UnsupportedOperationException(); }
	public static TexturedModel getCubeAll(Identifier id) { throw new UnsupportedOperationException(); }
	public interface Factory {
		TexturedModel get(Block block);
		default Identifier upload(Block block, BiConsumer<Identifier, ModelSupplier> writer) { throw new UnsupportedOperationException(); }
		default Identifier upload(Block block, String suffix, BiConsumer<Identifier, ModelSupplier> writer) { throw new UnsupportedOperationException(); }
		default TexturedModel.Factory andThen(Consumer<TextureMap> consumer) { throw new UnsupportedOperationException(); }
	}
	public TexturedModel() {}
}
