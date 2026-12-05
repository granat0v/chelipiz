package net.minecraft.client.data;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.item.ItemAsset;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.model.json.BlockModelDefinition;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ModelProvider implements DataProvider {
	private DataOutput.PathResolver blockstatesPathResolver;
	private DataOutput.PathResolver itemsPathResolver;
	private DataOutput.PathResolver modelsPathResolver;
	public ModelProvider(DataOutput output) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	static class BlockStateSuppliers implements Consumer<BlockModelDefinitionCreator> {
		private Map<Block, BlockModelDefinitionCreator> blockStateSuppliers;
		public void accept(BlockModelDefinitionCreator blockModelDefinitionCreator) { throw new UnsupportedOperationException(); }
		public void validate() { throw new UnsupportedOperationException(); }
		public CompletableFuture<?> writeAllToPath(DataWriter writer, DataOutput.PathResolver pathResolver) { throw new UnsupportedOperationException(); }
	}
	static class ItemAssets implements ItemModelOutput {
		private Map<Item, ItemAsset> itemAssets;
		private Map<Item, Item> aliasedAssets;
		public void accept(Item item, ItemModel.Unbaked model, ItemAsset.Properties properties) { throw new UnsupportedOperationException(); }
		private void accept(Item item, ItemAsset asset) { throw new UnsupportedOperationException(); }
		public void acceptAlias(Item base, Item alias) { throw new UnsupportedOperationException(); }
		public void resolveAndValidate() { throw new UnsupportedOperationException(); }
		public CompletableFuture<?> writeAllToPath(DataWriter writer, DataOutput.PathResolver pathResolver) { throw new UnsupportedOperationException(); }
	}
	static class ModelSuppliers implements BiConsumer<Identifier, ModelSupplier> {
		private Map<Identifier, ModelSupplier> modelSuppliers;
		public void accept(Identifier identifier, ModelSupplier modelSupplier) { throw new UnsupportedOperationException(); }
		public CompletableFuture<?> writeAllToPath(DataWriter writer, DataOutput.PathResolver pathResolver) { throw new UnsupportedOperationException(); }
	}
	public ModelProvider() {}
}
