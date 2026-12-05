package net.minecraft.client.data;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Streams;
import com.google.gson.JsonObject;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Stream;

public class Model {
	private Optional<Identifier> parent;
	private Set<TextureKey> requiredTextures;
	private Optional<String> variant;
	public Model(Optional<Identifier> parent, Optional<String> variant, TextureKey... requiredTextureKeys) { throw new UnsupportedOperationException(); }
	public Identifier getBlockSubModelId(Block block) { throw new UnsupportedOperationException(); }
	public Identifier upload(Block block, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public Identifier upload(Block block, String suffix, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public Identifier uploadWithoutVariant(Block block, String suffix, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public Identifier upload(Item item, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	public Identifier upload(Identifier id, TextureMap textures, BiConsumer<Identifier, ModelSupplier> modelCollector) { throw new UnsupportedOperationException(); }
	private Map<TextureKey, Identifier> createTextureMap(TextureMap textures) { throw new UnsupportedOperationException(); }
	public Model() {}
}
