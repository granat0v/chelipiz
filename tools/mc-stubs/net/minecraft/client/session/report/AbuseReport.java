package net.minecraft.client.session.report;

import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.datafixers.util.Either;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.UUID;

public abstract class AbuseReport {
	protected UUID reportId;
	protected Instant currentTime;
	protected UUID reportedPlayerUuid;
	protected String opinionComments;
	protected AbuseReportReason reason;
	protected boolean attested;
	public AbuseReport(UUID reportId, Instant currentTime, UUID reportedPlayerUuid) { throw new UnsupportedOperationException(); }
	public boolean playerUuidEquals(UUID uuid) { throw new UnsupportedOperationException(); }
	public abstract AbuseReport copy();
	public abstract Screen createReportScreen(Screen parent, AbuseReportContext context);
	public abstract static class Builder<R> {
		protected R report;
		protected AbuseReportLimits limits;
		public Builder(R report, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
		public R getReport() { throw new UnsupportedOperationException(); }
		public UUID getReportedPlayerUuid() { throw new UnsupportedOperationException(); }
		public String getOpinionComments() { throw new UnsupportedOperationException(); }
		public boolean isAttested() { throw new UnsupportedOperationException(); }
		public void setOpinionComments(String opinionComments) { throw new UnsupportedOperationException(); }
		public AbuseReportReason getReason() { throw new UnsupportedOperationException(); }
		public void setReason(AbuseReportReason reason) { throw new UnsupportedOperationException(); }
		public void setAttested(boolean attested) { throw new UnsupportedOperationException(); }
		public abstract boolean hasEnoughInfo();
		public AbuseReport.ValidationError validate() { throw new UnsupportedOperationException(); }
		public abstract Either<AbuseReport.ReportWithId, AbuseReport.ValidationError> build(AbuseReportContext context);
		public Builder() {}
	}
	public record ReportWithId(UUID id, AbuseReportType reportType, com.mojang.authlib.minecraft.report.AbuseReport report) {
	}
	public record ValidationError(Text message) {
		public static AbuseReport.ValidationError NO_REASON;
		public static AbuseReport.ValidationError NO_REPORTED_MESSAGES;
		public static AbuseReport.ValidationError TOO_MANY_MESSAGES;
		public static AbuseReport.ValidationError COMMENTS_TOO_LONG;
		public static AbuseReport.ValidationError NOT_ATTESTED;
		public Tooltip createTooltip() { throw new UnsupportedOperationException(); }
	}
	public AbuseReport() {}
}
