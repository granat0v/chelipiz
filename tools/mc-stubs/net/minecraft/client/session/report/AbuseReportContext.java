package net.minecraft.client.session.report;

import com.mojang.authlib.minecraft.UserApiService;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.session.report.log.ChatLog;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.UUID;

public final class AbuseReportContext {
	private static int MAX_LOGS;
	private AbuseReportSender sender;
	private ReporterEnvironment environment;
	private ChatLog chatLog;
	private AbuseReport draft;
	public AbuseReportContext(AbuseReportSender sender, ReporterEnvironment environment, ChatLog chatLog) { throw new UnsupportedOperationException(); }
	public static AbuseReportContext create(ReporterEnvironment environment, UserApiService userApiService) { throw new UnsupportedOperationException(); }
	public void tryShowDraftScreen(MinecraftClient client, Screen parent, Runnable callback, boolean quit) { throw new UnsupportedOperationException(); }
	public AbuseReportSender getSender() { throw new UnsupportedOperationException(); }
	public ChatLog getChatLog() { throw new UnsupportedOperationException(); }
	public boolean environmentEquals(ReporterEnvironment environment) { throw new UnsupportedOperationException(); }
	public void setDraft(AbuseReport draft) { throw new UnsupportedOperationException(); }
	public boolean hasDraft() { throw new UnsupportedOperationException(); }
	public boolean draftPlayerUuidEquals(UUID uuid) { throw new UnsupportedOperationException(); }
	public AbuseReportContext() {}
}
