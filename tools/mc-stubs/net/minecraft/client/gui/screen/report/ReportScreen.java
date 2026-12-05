package net.minecraft.client.gui.screen.report;

import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TaskScreen;
import net.minecraft.client.gui.screen.WarningScreen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.session.report.AbuseReport;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Nullables;
import net.minecraft.util.TextifiedException;
import org.slf4j.Logger;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public abstract class ReportScreen<B> extends Screen {
	private static Text REPORT_SENT_MESSAGE_TEXT;
	private static Text SENDING_TITLE_TEXT;
	private static Text SENT_TITLE_TEXT;
	private static Text ERROR_TITLE_TEXT;
	private static Text GENERIC_ERROR_TEXT;
	protected static Text SEND_TEXT;
	protected static Text OBSERVED_WHAT_TEXT;
	protected static Text SELECT_REASON_TEXT;
	private static Text DESCRIBE_TEXT;
	protected static Text MORE_COMMENTS_TEXT;
	private static Text COMMENTS_TEXT;
	private static Text ATTESTATION_TEXT;
	protected static int COMMENT_BOX_HEIGHT;
	protected static int SECTION_SPACING;
	protected static int CONTENT_WIDTH;
	protected static int PADDING;
	private static Logger LOGGER;
	protected Screen parent;
	protected AbuseReportContext context;
	protected DirectionalLayoutWidget layout;
	protected B reportBuilder;
	private CheckboxWidget checkbox;
	protected ButtonWidget sendButton;
	public ReportScreen(Text title, Screen parent, AbuseReportContext context, B reportBuilder) { throw new UnsupportedOperationException(); }
	protected EditBoxWidget createCommentsBox(int width, int height, Consumer<String> changeListener) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void addTitle() { throw new UnsupportedOperationException(); }
	protected abstract void addContent();
	protected void addAttestationCheckboxAndSendButton() { throw new UnsupportedOperationException(); }
	protected void onChange() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void trySend() { throw new UnsupportedOperationException(); }
	private void onSent() { throw new UnsupportedOperationException(); }
	private void onSendError(Throwable error) { throw new UnsupportedOperationException(); }
	private void showError(Text errorMessage) { throw new UnsupportedOperationException(); }
	void saveDraft() { throw new UnsupportedOperationException(); }
	void resetDraft() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	class DiscardWarningScreen extends WarningScreen {
		private static Text TITLE;
		private static Text MESSAGE;
		private static Text RETURN_BUTTON_TEXT;
		private static Text DRAFT_BUTTON_TEXT;
		private static Text DISCARD_BUTTON_TEXT;
		public DiscardWarningScreen() { throw new UnsupportedOperationException(); }
		protected LayoutWidget getLayout() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	}
	public ReportScreen() {}
}
