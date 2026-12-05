package net.minecraft.client.session.report;

import com.mojang.authlib.exceptions.MinecraftClientException;
import com.mojang.authlib.exceptions.MinecraftClientHttpException;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.authlib.yggdrasil.request.AbuseReportRequest;
import com.mojang.datafixers.util.Unit;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.TextifiedException;
import net.minecraft.util.Util;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public interface AbuseReportSender {
	static AbuseReportSender create(ReporterEnvironment environment, UserApiService userApiService) { throw new UnsupportedOperationException(); }
	CompletableFuture<Unit> send(UUID id, AbuseReportType type, com.mojang.authlib.minecraft.report.AbuseReport report);
	boolean canSendReports();
	default AbuseReportLimits getLimits() { throw new UnsupportedOperationException(); }
	public static class AbuseReportException extends TextifiedException {
		public AbuseReportException(Text text, Throwable throwable) { throw new UnsupportedOperationException(); }
		public AbuseReportException() {}
	}
	public record Impl(ReporterEnvironment environment, UserApiService userApiService) implements AbuseReportSender {
		private static Text SERVICE_UNAVAILABLE_ERROR_TEXT;
		private static Text HTTP_ERROR_TEXT;
		private static Text JSON_ERROR_TEXT;
		private static int REPORT_API_VERSION;
		public CompletableFuture<Unit> send(UUID id, AbuseReportType type, com.mojang.authlib.minecraft.report.AbuseReport report) { throw new UnsupportedOperationException(); }
		public boolean canSendReports() { throw new UnsupportedOperationException(); }
		private Text getErrorText(MinecraftClientHttpException exception) { throw new UnsupportedOperationException(); }
		private Text getErrorText(MinecraftClientException exception) { throw new UnsupportedOperationException(); }
		public AbuseReportLimits getLimits() { throw new UnsupportedOperationException(); }
	}
}
