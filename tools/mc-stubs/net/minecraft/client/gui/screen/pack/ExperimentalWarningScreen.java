package net.minecraft.client.gui.screen.pack;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import org.jspecify.annotations.Nullable;
import java.util.Collection;

public class ExperimentalWarningScreen extends Screen {
	private static Text TITLE;
	private static Text MESSAGE;
	private static Text DETAILS;
	private static int CONTENT_PADDING;
	private static int CONTENT_WIDTH;
	private BooleanConsumer callback;
	public Collection<ResourcePackProfile> enabledProfiles;
	private GridWidget grid;
	public ExperimentalWarningScreen(Collection<ResourcePackProfile> enabledProfiles, BooleanConsumer callback) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	class DetailsScreen extends Screen {
		private static Text TITLE;
		public ThreePartsLayoutWidget layout;
		private ExperimentalWarningScreen.DetailsScreen.PackListWidget packListWidget;
		public DetailsScreen() { throw new UnsupportedOperationException(); }
		protected void init() { throw new UnsupportedOperationException(); }
		protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		class PackListWidget extends AlwaysSelectedEntryListWidget<ExperimentalWarningScreen.DetailsScreen.PackListWidgetEntry> {
			public PackListWidget(MinecraftClient client, Collection<ResourcePackProfile> enabledProfiles) { throw new UnsupportedOperationException(); }
			public int getRowWidth() { throw new UnsupportedOperationException(); }
			public PackListWidget() {}
		}
		class PackListWidgetEntry extends AlwaysSelectedEntryListWidget.Entry<ExperimentalWarningScreen.DetailsScreen.PackListWidgetEntry> {
			private Text displayName;
			private Text details;
			private MultilineText multilineDetails;
			public PackListWidgetEntry(Text displayName, Text details, MultilineText multilineDetails) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public PackListWidgetEntry() {}
		}
	}
	public ExperimentalWarningScreen() {}
}
