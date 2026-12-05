package net.minecraft.client.gui.screen.report;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.EditBoxWidget;
import net.minecraft.client.gui.widget.LayoutWidgets;
import net.minecraft.client.gui.widget.TextWidget;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.UsernameAbuseReport;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public class UsernameReportScreen extends ReportScreen<UsernameAbuseReport.Builder> {
	private static Text TITLE_TEXT;
	private static Text COMMENT_BOX_LABEL;
	private EditBoxWidget commentsBox;
	public UsernameReportScreen(Screen parent, AbuseReportContext context, UsernameAbuseReport.Builder reportBuilder) { throw new UnsupportedOperationException(); }
	public UsernameReportScreen(Screen parent, AbuseReportContext context, UUID reportedPlayerUuid, String username) { throw new UnsupportedOperationException(); }
	public UsernameReportScreen(Screen parent, AbuseReportContext context, UsernameAbuseReport report) { throw new UnsupportedOperationException(); }
	protected void addContent() { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public UsernameReportScreen() {}
}
