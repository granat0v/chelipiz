package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.realms.ServiceQuality;
import net.minecraft.client.realms.dto.RealmsRegion;
import net.minecraft.client.realms.dto.RegionSelectionMethod;
import net.minecraft.client.realms.gui.screen.tab.RealmsSettingsTab;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

public class RealmsRegionPreferenceScreen extends Screen {
	private static Text TITLE_TEXT;
	private static int ENTRY_PADDING;
	private ThreePartsLayoutWidget layout;
	private Screen parent;
	private BiConsumer<RegionSelectionMethod, RealmsRegion> onRegionChanged;
	public Map<RealmsRegion, ServiceQuality> availableRegions;
	private RealmsRegionPreferenceScreen.RegionListWidget regionList;
	public RealmsSettingsTab.Region currentRegion;
	private ButtonWidget doneButton;
	public RealmsRegionPreferenceScreen(Screen parent, BiConsumer<RegionSelectionMethod, RealmsRegion> onRegionChanged, Map<RealmsRegion, ServiceQuality> availableRegions, RealmsSettingsTab.Region textSupplier) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	void onDone() { throw new UnsupportedOperationException(); }
	void refreshDoneButton() { throw new UnsupportedOperationException(); }
	class RegionListWidget extends AlwaysSelectedEntryListWidget<RealmsRegionPreferenceScreen.RegionListWidget.RegionEntry> {
		public RegionListWidget() { throw new UnsupportedOperationException(); }
		public void setSelected(RealmsRegionPreferenceScreen.RegionListWidget.RegionEntry regionEntry) { throw new UnsupportedOperationException(); }
		class RegionEntry extends AlwaysSelectedEntryListWidget.Entry<RealmsRegionPreferenceScreen.RegionListWidget.RegionEntry> {
			public RealmsSettingsTab.Region region;
			private Text name;
			public RegionEntry(RegionSelectionMethod selectionMethod, RealmsRegion region) { throw new UnsupportedOperationException(); }
			public RegionEntry(RealmsSettingsTab.Region region) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
			public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
			public RegionEntry() {}
		}
	}
	public RealmsRegionPreferenceScreen() {}
}
