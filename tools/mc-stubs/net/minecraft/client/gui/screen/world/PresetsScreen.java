package net.minecraft.client.gui.screen.world;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.world.GeneratorOptionsHolder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FlatLevelGeneratorPresetTags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.structure.StructureSet;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.FlatLevelGeneratorPreset;
import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
import net.minecraft.world.gen.chunk.FlatChunkGeneratorLayer;
import net.minecraft.world.gen.feature.PlacedFeature;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.stream.Collectors;

public class PresetsScreen extends Screen {
	static Identifier SLOT_TEXTURE;
	static Logger LOGGER;
	private static int ICON_SIZE;
	private static int BUTTON_HEIGHT;
	private static int ICON_BACKGROUND_OFFSET_X;
	private static int ICON_BACKGROUND_OFFSET_Y;
	private static int ICON_OFFSET_X;
	private static int ICON_OFFSET_Y;
	private static RegistryKey<Biome> BIOME_KEY;
	public static Text UNKNOWN_PRESET_TEXT;
	private CustomizeFlatLevelScreen parent;
	private Text shareText;
	private Text listText;
	private PresetsScreen.SuperflatPresetsListWidget listWidget;
	private ButtonWidget selectPresetButton;
	public TextFieldWidget customPresetField;
	public FlatChunkGeneratorConfig config;
	public PresetsScreen(CustomizeFlatLevelScreen parent) { throw new UnsupportedOperationException(); }
	private static FlatChunkGeneratorLayer parseLayerString(RegistryEntryLookup<Block> blockLookup, String layer, int layerStartHeight) { throw new UnsupportedOperationException(); }
	private static List<FlatChunkGeneratorLayer> parsePresetLayersString(RegistryEntryLookup<Block> blockLookup, String layers) { throw new UnsupportedOperationException(); }
	public static FlatChunkGeneratorConfig parsePresetString(RegistryEntryLookup<Block> blockLookup, RegistryEntryLookup<Biome> biomeLookup, RegistryEntryLookup<StructureSet> structureSetLookup, RegistryEntryLookup<PlacedFeature> placedFeatureLookup, String preset, FlatChunkGeneratorConfig config) { throw new UnsupportedOperationException(); }
	static String getGeneratorConfigString(FlatChunkGeneratorConfig config) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void updateSelectButton(boolean hasSelected) { throw new UnsupportedOperationException(); }
	class SuperflatPresetsListWidget extends AlwaysSelectedEntryListWidget<PresetsScreen.SuperflatPresetsListWidget.SuperflatPresetEntry> {
		public SuperflatPresetsListWidget(DynamicRegistryManager dynamicRegistryManager, FeatureSet featureSet) { throw new UnsupportedOperationException(); }
		public void setSelected(PresetsScreen.SuperflatPresetsListWidget.SuperflatPresetEntry superflatPresetEntry) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public class SuperflatPresetEntry extends AlwaysSelectedEntryListWidget.Entry<PresetsScreen.SuperflatPresetsListWidget.SuperflatPresetEntry> {
			private static Identifier STATS_ICONS_TEXTURE;
			private FlatLevelGeneratorPreset preset;
			private Text text;
			public SuperflatPresetEntry(RegistryEntry<FlatLevelGeneratorPreset> preset) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
			void setPreset() { throw new UnsupportedOperationException(); }
			private void renderIcon(DrawContext context, int x, int y, Item iconItem) { throw new UnsupportedOperationException(); }
			private void drawIconBackground(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public SuperflatPresetEntry() {}
		}
		public SuperflatPresetsListWidget() {}
	}
	public PresetsScreen() {}
}
