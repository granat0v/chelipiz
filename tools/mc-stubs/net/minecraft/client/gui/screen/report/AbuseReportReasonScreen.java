package net.minecraft.client.gui.screen.report;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.session.report.AbuseReportReason;
import net.minecraft.client.session.report.AbuseReportType;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Nullables;
import net.minecraft.util.Urls;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public class AbuseReportReasonScreen extends Screen {
	private static Text TITLE_TEXT;
	private static Text DESCRIPTION_TEXT;
	private static Text READ_INFO_TEXT;
	private static int CONTENT_WIDTH;
	private static int REASON_LIST_HEIGHT;
	private static int DESCRIPTION_PADDING;
	private static int DESCRIPTION_INDENT;
	private static int LINE_HEIGHT;
	private Screen parent;
	private AbuseReportReasonScreen.ReasonListWidget reasonList;
	public AbuseReportReason reason;
	private Consumer<AbuseReportReason> reasonConsumer;
	public ThreePartsLayoutWidget layout;
	public AbuseReportType reportType;
	public AbuseReportReasonScreen(Screen parent, AbuseReportReason reason, AbuseReportType reportType, Consumer<AbuseReportReason> reasonConsumer) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private int getContentLeft() { throw new UnsupportedOperationException(); }
	private int getContentRight() { throw new UnsupportedOperationException(); }
	private int getContentTop() { throw new UnsupportedOperationException(); }
	private int getContentBottom() { throw new UnsupportedOperationException(); }
	private int getWidth() { throw new UnsupportedOperationException(); }
	private int getHeight() { throw new UnsupportedOperationException(); }
	int getReasonListHeight() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public class ReasonListWidget extends AlwaysSelectedEntryListWidget<AbuseReportReasonScreen.ReasonListWidget.ReasonEntry> {
		public ReasonListWidget(MinecraftClient client) { throw new UnsupportedOperationException(); }
		public AbuseReportReasonScreen.ReasonListWidget.ReasonEntry getEntry(AbuseReportReason reason) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		public void setSelected(AbuseReportReasonScreen.ReasonListWidget.ReasonEntry reasonEntry) { throw new UnsupportedOperationException(); }
		public class ReasonEntry extends AlwaysSelectedEntryListWidget.Entry<AbuseReportReasonScreen.ReasonListWidget.ReasonEntry> {
			public AbuseReportReason reason;
			public ReasonEntry(AbuseReportReason reason) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
			public AbuseReportReason getReason() { throw new UnsupportedOperationException(); }
			public ReasonEntry() {}
		}
		public ReasonListWidget() {}
	}
	public AbuseReportReasonScreen() {}
}
