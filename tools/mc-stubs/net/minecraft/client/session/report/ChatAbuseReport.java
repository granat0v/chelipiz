package net.minecraft.client.session.report;

import com.google.common.collect.Lists;
import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.authlib.minecraft.report.ReportChatMessage;
import com.mojang.authlib.minecraft.report.ReportEvidence;
import com.mojang.authlib.minecraft.report.ReportedEntity;
import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.report.ChatReportScreen;
import net.minecraft.client.session.report.log.ReceivedMessage;
import net.minecraft.network.message.MessageBody;
import net.minecraft.network.message.MessageLink;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.util.Nullables;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class ChatAbuseReport extends AbuseReport {
	public IntSet selectedMessages;
	public ChatAbuseReport(UUID reportId, Instant currentTime, UUID reportedPlayerUuid) { throw new UnsupportedOperationException(); }
	public void toggleMessageSelection(int index, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
	public ChatAbuseReport copy() { throw new UnsupportedOperationException(); }
	public Screen createReportScreen(Screen parent, AbuseReportContext context) { throw new UnsupportedOperationException(); }
	public static class Builder extends AbuseReport.Builder<ChatAbuseReport> {
		public Builder(ChatAbuseReport report, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
		public Builder(UUID reportedPlayerUuid, AbuseReportLimits limits) { throw new UnsupportedOperationException(); }
		public IntSet getSelectedMessages() { throw new UnsupportedOperationException(); }
		public void toggleMessageSelection(int index) { throw new UnsupportedOperationException(); }
		public boolean isMessageSelected(int index) { throw new UnsupportedOperationException(); }
		public boolean hasEnoughInfo() { throw new UnsupportedOperationException(); }
		public AbuseReport.ValidationError validate() { throw new UnsupportedOperationException(); }
		public Either<AbuseReport.ReportWithId, AbuseReport.ValidationError> build(AbuseReportContext context) { throw new UnsupportedOperationException(); }
		private ReportEvidence collectEvidences(AbuseReportContext context) { throw new UnsupportedOperationException(); }
		private ReportChatMessage toReportChatMessage(ReceivedMessage.ChatMessage message, boolean selected) { throw new UnsupportedOperationException(); }
		public ChatAbuseReport.Builder copy() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public ChatAbuseReport() {}
}
