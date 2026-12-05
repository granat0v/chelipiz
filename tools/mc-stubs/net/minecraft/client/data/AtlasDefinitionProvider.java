package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.BellBlockEntityRenderer;
import net.minecraft.client.render.block.entity.ConduitBlockEntityRenderer;
import net.minecraft.client.render.block.entity.EnchantingTableBlockEntityRenderer;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.texture.atlas.*;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.SpriteMapper;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.item.equipment.trim.ArmorTrimAssets;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.item.equipment.trim.ArmorTrimPatterns;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AtlasDefinitionProvider implements DataProvider {
	private static Identifier TRIM_PALETTES_ID;
	private static Map<String, Identifier> TRIM_ASSET_SUFFIX_TO_COLOR_PALETTE;
	private static List<RegistryKey<ArmorTrimPattern>> ARMOR_TRIM_PATTERN_KEYS;
	private static List<EquipmentModel.LayerType> EQUIPMENT_MODEL_LAYER_TYPES;
	private DataOutput.PathResolver pathResolver;
	public AtlasDefinitionProvider(DataOutput output) { throw new UnsupportedOperationException(); }
	private static List<Identifier> getArmorTrimTextures() { throw new UnsupportedOperationException(); }
	private static AtlasSource createSingleAtlasSource(SpriteIdentifier spriteId) { throw new UnsupportedOperationException(); }
	private static AtlasSource createDirectoryAtlasSource(SpriteMapper spriteMapper) { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createAtlasSources(SpriteMapper spriteMapper) { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createAtlasSources(String directorySource) { throw new UnsupportedOperationException(); }
	private static Stream<ArmorTrimAssets.AssetId> streamTrimAssets() { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createArmorTrimsAtlasSources() { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createBlocksAtlasSources() { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createItemsAtlasSources() { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createBannerPatternsAtlasSources() { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createShieldAtlasSources() { throw new UnsupportedOperationException(); }
	private static List<AtlasSource> createGuiAtlasSources() { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<?> runForAtlas(DataWriter writer, Identifier atlasId, List<AtlasSource> atlasSources) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public AtlasDefinitionProvider() {}
}
