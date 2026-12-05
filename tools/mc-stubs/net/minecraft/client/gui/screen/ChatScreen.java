package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.text.*;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringHelper;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;

public class ChatScreen extends Screen {
	public static double SHIFT_SCROLL_AMOUNT;
	private static int KEY_BACKSPACE;
	private static int KEY_DOWN;
	private static int KEY_UP;
	private static int KEY_PAGE_UP;
	private static int KEY_PAGE_DOWN;
	private static int CHAT_FIELD_HEIGHT;
	private static int CHAT_FIELD_MARGIN;
	private static int CHAT_FIELD_BOTTOM_OFFSET;
	private static int SUGGESTION_LINES;
	private static int SUGGESTION_BACKGROUND_COLOR;
	private static Text USAGE_TEXT;
	private String chatLastMessage;
	private int messageHistoryIndex;
	protected TextFieldWidget chatField;
	protected String originalChatText;
	protected boolean draft;
	protected CloseReason closeReason;
	public ChatInputSuggestor chatInputSuggestor;
	public ChatScreen(String text, boolean draft) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	protected boolean shouldNotSaveDraft() { throw new UnsupportedOperationException(); }
	private void onChatFieldUpdate(String chatText) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	private boolean shouldInsert() { throw new UnsupportedOperationException(); }
	private boolean handleClickEvent(Style style, boolean insert) { throw new UnsupportedOperationException(); }
	public void insertText(String text, boolean override) { throw new UnsupportedOperationException(); }
	public void setChatFromHistory(int offset) { throw new UnsupportedOperationException(); }
	private OrderedText format(String text, int firstCharacterIndex) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean keepOpenThroughPortal() { throw new UnsupportedOperationException(); }
	protected void addScreenNarrations(NarrationMessageBuilder messageBuilder) { throw new UnsupportedOperationException(); }
	public void sendMessage(String chatText, boolean addToHistory) { throw new UnsupportedOperationException(); }
	public String normalize(String chatText) { throw new UnsupportedOperationException(); }
	protected enum CloseReason {
		INTENTIONAL, INTERRUPTED, DONE;
	}
	public interface Factory<T> {
		T create(String string, boolean draft);
	}
	public ChatScreen() {}
}
