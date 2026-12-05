package net.minecraft.client.gui.screen.world;

import com.ibm.icu.text.Collator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.world.GeneratorOptionsHolder;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Language;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import org.jspecify.annotations.Nullable;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;

public class CustomizeBuffetLevelScreen extends Screen {
	private static Text SEARCH_TEXT;
	private static int BIOME_LIST_PADDING;
	private static int SEARCH_FIELD_HEIGHT;
	public ThreePartsLayoutWidget layout;
	private Screen parent;
	private Consumer<RegistryEntry<Biome>> onDone;
	public Registry<Biome> biomeRegistry;
	private CustomizeBuffetLevelScreen.BuffetBiomesListWidget biomeSelectionList;
	public RegistryEntry<Biome> biome;
	private ButtonWidget confirmButton;
	public CustomizeBuffetLevelScreen(Screen parent, GeneratorOptionsHolder generatorOptionsHolder, Consumer<RegistryEntry<Biome>> onDone) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	void refreshConfirmButton() { throw new UnsupportedOperationException(); }
	class BuffetBiomesListWidget extends AlwaysSelectedEntryListWidget<CustomizeBuffetLevelScreen.BuffetBiomesListWidget.BuffetBiomeItem> {
		public BuffetBiomesListWidget() { throw new UnsupportedOperationException(); }
		private void onSearch(String search) { throw new UnsupportedOperationException(); }
		public void setSelected(CustomizeBuffetLevelScreen.BuffetBiomesListWidget.BuffetBiomeItem buffetBiomeItem) { throw new UnsupportedOperationException(); }
		class BuffetBiomeItem extends AlwaysSelectedEntryListWidget.Entry<CustomizeBuffetLevelScreen.BuffetBiomesListWidget.BuffetBiomeItem> {
			public RegistryEntry.Reference<Biome> biome;
			public Text text;
			public BuffetBiomeItem(RegistryEntry.Reference<Biome> biome) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
			public BuffetBiomeItem() {}
		}
	}
	public CustomizeBuffetLevelScreen() {}
}
