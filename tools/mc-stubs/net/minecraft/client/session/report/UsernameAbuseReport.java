package net.minecraft.client.session.report;

import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.authlib.minecraft.report.ReportedEntity;
import com.mojang.datafixers.util.Either;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.report.UsernameReportScreen;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.UUID;

public class UsernameAbuseReport extends AbuseReport {
	private String username;
	public UsernameAbuseReport(UUID reportId, Instant currentTime, UUID reportedPlayerUuid, String username) { throw new UnsupportedOperationException(); }
	public String getUsername() { throw new UnsupportedOperationException(); }
	public UsernameAbuseReport copy() { throw new UnsupportedOperationException(); }
	public Screen createReportScreen(Screen parent, AbuseReportContext context) { throw new UnsupportedOperationException(); }
	public static class Builder extends AbuseReport.Builder<UsernameAbuseReport> {
		public Builder(UsernameAbuseReport report, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
		public Builder(UUID reportedPlayerUuid, String username, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
		public boolean hasEnoughInfo() { throw new UnsupportedOperationException(); }
		public AbuseReport.ValidationError validate() { throw new UnsupportedOperationException(); }
		public Either<AbuseReport.ReportWithId, AbuseReport.ValidationError> build(AbuseReportContext context) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public UsernameAbuseReport() {}
}
