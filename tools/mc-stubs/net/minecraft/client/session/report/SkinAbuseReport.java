package net.minecraft.client.session.report;

import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.authlib.minecraft.report.ReportedEntity;
import com.mojang.datafixers.util.Either;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.report.SkinReportScreen;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.AssetInfo;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

public class SkinAbuseReport extends AbuseReport {
	public Supplier<SkinTextures> skinSupplier;
	public SkinAbuseReport(UUID reportId, Instant currentTime, UUID reportedPlayerUuid, Supplier<SkinTextures> skinSupplier) { throw new UnsupportedOperationException(); }
	public Supplier<SkinTextures> getSkinSupplier() { throw new UnsupportedOperationException(); }
	public SkinAbuseReport copy() { throw new UnsupportedOperationException(); }
	public Screen createReportScreen(Screen parent, AbuseReportContext context) { throw new UnsupportedOperationException(); }
	public static class Builder extends AbuseReport.Builder<SkinAbuseReport> {
		public Builder(SkinAbuseReport report, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
		public Builder(UUID reportedPlayerUuid, Supplier<SkinTextures> skinSupplier, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
		public boolean hasEnoughInfo() { throw new UnsupportedOperationException(); }
		public AbuseReport.ValidationError validate() { throw new UnsupportedOperationException(); }
		public Either<AbuseReport.ReportWithId, AbuseReport.ValidationError> build(AbuseReportContext context) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public SkinAbuseReport() {}
}
