package net.minecraft.client.gui.screen.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
import net.minecraft.world.gen.chunk.FlatChunkGeneratorLayer;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Consumer;

public class CustomizeFlatLevelScreen extends Screen {
	private static Text TITLE;
	static Identifier SLOT_TEXTURE;
	private static int ICON_SIZE;
	private static int BUTTON_HEIGHT;
	private static int ICON_BACKGROUND_OFFSET_X;
	private static int ICON_BACKGROUND_OFFSET_Y;
	private static int ICON_OFFSET_X;
	private static int ICON_OFFSET_Y;
	private ThreePartsLayoutWidget layout;
	protected CreateWorldScreen parent;
	private Consumer<FlatChunkGeneratorConfig> configConsumer;
	public FlatChunkGeneratorConfig config;
	private CustomizeFlatLevelScreen.SuperflatLayersListWidget layers;
	private ButtonWidget widgetButtonRemoveLayer;
	public CustomizeFlatLevelScreen(CreateWorldScreen parent, Consumer<FlatChunkGeneratorConfig> configConsumer, FlatChunkGeneratorConfig config) { throw new UnsupportedOperationException(); }
	public FlatChunkGeneratorConfig getConfig() { throw new UnsupportedOperationException(); }
	public void setConfig(FlatChunkGeneratorConfig config) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	void updateRemoveLayerButton() { throw new UnsupportedOperationException(); }
	private boolean hasLayerSelected() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	class SuperflatLayersListWidget extends AlwaysSelectedEntryListWidget<CustomizeFlatLevelScreen.SuperflatLayersListWidget.Entry> {
		static Text LAYER_MATERIAL_TEXT;
		static Text HEIGHT_TEXT;
		private static int HEADER_HEIGHT;
		public SuperflatLayersListWidget() { throw new UnsupportedOperationException(); }
		private void refreshLayers() { throw new UnsupportedOperationException(); }
		public void setSelected(CustomizeFlatLevelScreen.SuperflatLayersListWidget.Entry entry) { throw new UnsupportedOperationException(); }
		public void updateLayers() { throw new UnsupportedOperationException(); }
		void removeLayer(CustomizeFlatLevelScreen.SuperflatLayersListWidget.SuperflatLayerEntry layer) { throw new UnsupportedOperationException(); }
		abstract static class Entry extends AlwaysSelectedEntryListWidget.Entry<CustomizeFlatLevelScreen.SuperflatLayersListWidget.Entry> {
		}
		static class HeaderEntry extends CustomizeFlatLevelScreen.SuperflatLayersListWidget.Entry {
			private TextRenderer textRenderer;
			public HeaderEntry(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public HeaderEntry() {}
		}
		class SuperflatLayerEntry extends CustomizeFlatLevelScreen.SuperflatLayersListWidget.Entry {
			public FlatChunkGeneratorLayer layer;
			private int index;
			public SuperflatLayerEntry(FlatChunkGeneratorLayer layer, int index) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			private ItemStack createItemStackFor(BlockState state) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
			private void renderIcon(DrawContext context, int x, int y, ItemStack iconItem) { throw new UnsupportedOperationException(); }
			private void renderIconBackgroundTexture(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
			public SuperflatLayerEntry() {}
		}
	}
	public CustomizeFlatLevelScreen() {}
}
