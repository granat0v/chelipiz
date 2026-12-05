package net.minecraft.client.gui.screen.report;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.AbuseReportReason;
import net.minecraft.client.session.report.AbuseReportType;
import net.minecraft.client.session.report.SkinAbuseReport;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import java.util.UUID;
import java.util.function.Supplier;

public class SkinReportScreen extends ReportScreen<SkinAbuseReport.Builder> {
	private static int SKIN_WIDGET_WIDTH;
	private static int REASON_BUTTON_AND_COMMENTS_BOX_WIDTH;
	private static Text TITLE_TEXT;
	private EditBoxWidget commentsBox;
	private ButtonWidget selectReasonButton;
	public SkinReportScreen(Screen parent, AbuseReportContext context, SkinAbuseReport.Builder reportBuilder) { throw new UnsupportedOperationException(); }
	public SkinReportScreen(Screen parent, AbuseReportContext context, UUID reportedPlayerUuid, Supplier<SkinTextures> skinSupplier) { throw new UnsupportedOperationException(); }
	public SkinReportScreen(Screen parent, AbuseReportContext context, SkinAbuseReport report) { throw new UnsupportedOperationException(); }
	protected void addContent() { throw new UnsupportedOperationException(); }
	protected void onChange() { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public SkinReportScreen() {}
}
