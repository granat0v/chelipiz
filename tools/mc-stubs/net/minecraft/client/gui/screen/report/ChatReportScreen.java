package net.minecraft.client.gui.screen.report;

import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.EditBoxWidget;
import net.minecraft.client.gui.widget.LayoutWidgets;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.AbuseReportReason;
import net.minecraft.client.session.report.AbuseReportType;
import net.minecraft.client.session.report.ChatAbuseReport;
import net.minecraft.text.Text;
import java.util.UUID;

public class ChatReportScreen extends ReportScreen<ChatAbuseReport.Builder> {
	private static Text TITLE_TEXT;
	private static Text SELECT_CHAT_TEXT;
	private EditBoxWidget commentsBox;
	private ButtonWidget selectChatButton;
	private ButtonWidget selectReasonButton;
	public ChatReportScreen(Screen parent, AbuseReportContext context, ChatAbuseReport.Builder reportBuilder) { throw new UnsupportedOperationException(); }
	public ChatReportScreen(Screen parent, AbuseReportContext reporter, UUID reportedPlayerUuid) { throw new UnsupportedOperationException(); }
	public ChatReportScreen(Screen parent, AbuseReportContext context, ChatAbuseReport report) { throw new UnsupportedOperationException(); }
	protected void addContent() { throw new UnsupportedOperationException(); }
	protected void onChange() { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public ChatReportScreen() {}
}
