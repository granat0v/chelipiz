package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.session.telemetry.TelemetryEventProperty;
import net.minecraft.client.session.telemetry.TelemetryEventType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.DoubleConsumer;

public class TelemetryEventWidget extends ScrollableTextFieldWidget {
	private static int MARGIN_X;
	private static String REQUIRED_TRANSLATION_KEY;
	private static String OPTIONAL_TRANSLATION_KEY;
	private static String DISABLED_TRANSLATION_KEY;
	private static Text PROPERTY_TITLE_TEXT;
	private TextRenderer textRenderer;
	private TelemetryEventWidget.Contents contents;
	private DoubleConsumer scrollConsumer;
	public TelemetryEventWidget(int x, int y, int width, int height, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void refresh(boolean optionalTelemetryEnabled) { throw new UnsupportedOperationException(); }
	public void initContents() { throw new UnsupportedOperationException(); }
	private TelemetryEventWidget.Contents collectContents(boolean optionalTelemetryEnabled) { throw new UnsupportedOperationException(); }
	public void setScrollConsumer(DoubleConsumer scrollConsumer) { throw new UnsupportedOperationException(); }
	public void setScrollY(double scrollY) { throw new UnsupportedOperationException(); }
	protected int getContentsHeight() { throw new UnsupportedOperationException(); }
	protected double getDeltaYPerScroll() { throw new UnsupportedOperationException(); }
	protected void renderContents(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	private Text formatTitleText(Text title, boolean disabled) { throw new UnsupportedOperationException(); }
	private void appendEventInfo(TelemetryEventWidget.ContentsBuilder builder, TelemetryEventType eventType, boolean disabled) { throw new UnsupportedOperationException(); }
	private void appendProperties(TelemetryEventType eventType, TelemetryEventWidget.ContentsBuilder builder, boolean disabled) { throw new UnsupportedOperationException(); }
	private int getGridWidth() { throw new UnsupportedOperationException(); }
	record Contents(LayoutWidget grid, Text narration) {
	}
	static class ContentsBuilder {
		private int gridWidth;
		private DirectionalLayoutWidget layout;
		private MutableText narration;
		public ContentsBuilder(int gridWidth) { throw new UnsupportedOperationException(); }
		public void appendTitle(TextRenderer textRenderer, Text title) { throw new UnsupportedOperationException(); }
		public void appendTitle(TextRenderer textRenderer, Text title, int marginBottom) { throw new UnsupportedOperationException(); }
		public void appendText(TextRenderer textRenderer, Text text) { throw new UnsupportedOperationException(); }
		public void appendSpace(int height) { throw new UnsupportedOperationException(); }
		public TelemetryEventWidget.Contents build() { throw new UnsupportedOperationException(); }
		public ContentsBuilder() {}
	}
	public TelemetryEventWidget() {}
}
