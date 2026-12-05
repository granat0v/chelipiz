package net.minecraft.client.gui.screen.report;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.message.MessageTrustStatus;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.ChatAbuseReport;
import net.minecraft.client.session.report.MessagesListAdder;
import net.minecraft.client.session.report.log.ReceivedMessage;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Language;
import net.minecraft.util.Nullables;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ChatSelectionScreen extends Screen {
	static Identifier CHECKMARK_ICON_TEXTURE;
	private static Text TITLE_TEXT;
	private static Text CONTEXT_TEXT;
	private static int ENTRY_HEIGHT;
	private Screen parent;
	private AbuseReportContext reporter;
	private ButtonWidget doneButton;
	private MultilineText contextMessage;
	private ChatSelectionScreen.SelectionListWidget selectionList;
	public ChatAbuseReport.Builder report;
	private Consumer<ChatAbuseReport.Builder> newReportConsumer;
	private MessagesListAdder listAdder;
	public ChatSelectionScreen(Screen parent, AbuseReportContext reporter, ChatAbuseReport.Builder report, Consumer<ChatAbuseReport.Builder> newReportConsumer) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private boolean isSentByReportedPlayer(ReceivedMessage message) { throw new UnsupportedOperationException(); }
	private void addMessages() { throw new UnsupportedOperationException(); }
	void addMoreMessages() { throw new UnsupportedOperationException(); }
	void setDoneButtonActivation() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public class SelectionListWidget extends AlwaysSelectedEntryListWidget<ChatSelectionScreen.SelectionListWidget.Entry> implements MessagesListAdder.MessagesList {
		public static int ENTRY_HEIGHT;
		private ChatSelectionScreen.SelectionListWidget.SenderEntryPair lastSenderEntryPair;
		public SelectionListWidget(MinecraftClient client, int contextMessagesHeight) { throw new UnsupportedOperationException(); }
		public void setScrollY(double scrollY) { throw new UnsupportedOperationException(); }
		public void addMessage(int index, ReceivedMessage.ChatMessage message) { throw new UnsupportedOperationException(); }
		private void addSenderEntry(ReceivedMessage.ChatMessage message, boolean fromReportedPlayer) { throw new UnsupportedOperationException(); }
		public void addText(Text text) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		public int getDisplayedItemCount() { throw new UnsupportedOperationException(); }
		protected void renderEntry(DrawContext drawContext, int mouseX, int mouseY, float deltaTicks, Entry entry) { throw new UnsupportedOperationException(); }
		private boolean shouldHighlight(Entry entry) { throw new UnsupportedOperationException(); }
		protected ChatSelectionScreen.SelectionListWidget.Entry getNeighboringEntry(NavigationDirection navigationDirection) { throw new UnsupportedOperationException(); }
		public void setSelected(ChatSelectionScreen.SelectionListWidget.Entry entry) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public int getContextMessageY() { throw new UnsupportedOperationException(); }
		public abstract static class Entry extends AlwaysSelectedEntryListWidget.Entry<ChatSelectionScreen.SelectionListWidget.Entry> {
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public boolean isSelected() { throw new UnsupportedOperationException(); }
			public boolean canSelect() { throw new UnsupportedOperationException(); }
			public boolean isHighlightedOnHover() { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		}
		public class MessageEntry extends ChatSelectionScreen.SelectionListWidget.Entry {
			private static int CHECKMARK_WIDTH;
			private static int CHECKMARK_HEIGHT;
			private static int CHAT_MESSAGE_LEFT_MARGIN;
			private static int INDICATOR_LEFT_MARGIN;
			private int index;
			private StringVisitable truncatedContent;
			private Text narration;
			private List<OrderedText> fullContent;
			private MessageIndicator.Icon indicatorIcon;
			private List<OrderedText> originalContent;
			private boolean fromReportedPlayer;
			private boolean isChatMessage;
			public MessageEntry(int index, Text message, Text narration, MessageIndicator indicator, boolean fromReportedPlayer, boolean isChatMessage) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			private void renderIndicator(DrawContext context, int x, int y, int entryHeight, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
			private void drawCheckmark(DrawContext context, int y, int x, int entryHeight) { throw new UnsupportedOperationException(); }
			private int getTextWidth() { throw new UnsupportedOperationException(); }
			private int getIndent() { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
			public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
			public boolean isSelected() { throw new UnsupportedOperationException(); }
			public boolean canSelect() { throw new UnsupportedOperationException(); }
			public boolean isHighlightedOnHover() { throw new UnsupportedOperationException(); }
			private boolean toggle() { throw new UnsupportedOperationException(); }
			public MessageEntry() {}
		}
		public class SenderEntry extends ChatSelectionScreen.SelectionListWidget.Entry {
			private static int PLAYER_SKIN_SIZE;
			private static int ICON_PADDING;
			private Text headingText;
			private Supplier<SkinTextures> skinTexturesSupplier;
			private boolean fromReportedPlayer;
			public SenderEntry(GameProfile gameProfile, Text headingText, boolean fromReportedPlayer) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public SenderEntry() {}
		}
		record SenderEntryPair(UUID sender, ChatSelectionScreen.SelectionListWidget.Entry entry) {
			public boolean senderEquals(ChatSelectionScreen.SelectionListWidget.SenderEntryPair pair) { throw new UnsupportedOperationException(); }
		}
		public static class SeparatorEntry extends ChatSelectionScreen.SelectionListWidget.Entry {
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		}
		public class TextEntry extends ChatSelectionScreen.SelectionListWidget.Entry {
			private Text text;
			public TextEntry(Text text) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public TextEntry() {}
		}
		public SelectionListWidget() {}
	}
	public ChatSelectionScreen() {}
}
