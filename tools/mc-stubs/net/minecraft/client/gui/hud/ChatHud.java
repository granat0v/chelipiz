package net.minecraft.client.gui.hud;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.network.message.ChatVisibility;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.*;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Nullables;
import net.minecraft.util.collection.ArrayListDeque;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.function.Consumer;

public class ChatHud {
	private static Logger LOGGER;
	private static int MAX_MESSAGES;
	private static int PADDING;
	private static int OFFSET_FROM_BOTTOM;
	private static int MAX_WIDTH;
	private static int REMOVAL_QUEUE_TICKS;
	private static Text DELETED_MARKER_TEXT;
	public static int LINE_HEIGHT;
	public static Identifier EXPAND_CHAT_QUEUE_ID;
	private static Style CHAT_QUEUE_STYLE;
	public MinecraftClient client;
	private ArrayListDeque<String> messageHistory;
	private List<ChatHudLine> messages;
	private List<ChatHudLine.Visible> visibleMessages;
	private int scrolledLines;
	private boolean hasUnreadNewMessages;
	private ChatHud.Draft draft;
	private ChatScreen screen;
	private List<ChatHud.RemovalQueuedMessage> removalQueue;
	public ChatHud(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void tickRemovalQueueIfExists() { throw new UnsupportedOperationException(); }
	private int forEachVisibleLine(ChatHud.OpacityRule opacityRule, ChatHud.LineConsumer lineConsumer) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, TextRenderer textRenderer, int currentTick, int mouseX, int mouseY, boolean interactable, boolean bl) { throw new UnsupportedOperationException(); }
	public void render(DrawnTextConsumer textConsumer, int windowHeight, int currentTick, boolean expanded) { throw new UnsupportedOperationException(); }
	private void render(ChatHud.Backend drawer, int windowHeight, int currentTick, boolean expanded) { throw new UnsupportedOperationException(); }
	private boolean isChatHidden() { throw new UnsupportedOperationException(); }
	public void clear(boolean clearHistory) { throw new UnsupportedOperationException(); }
	public void addMessage(Text message) { throw new UnsupportedOperationException(); }
	public void addMessage(Text message, MessageSignatureData signatureData, MessageIndicator indicator) { throw new UnsupportedOperationException(); }
	private void logChatMessage(ChatHudLine message) { throw new UnsupportedOperationException(); }
	private void addVisibleMessage(ChatHudLine message) { throw new UnsupportedOperationException(); }
	private void addMessage(ChatHudLine message) { throw new UnsupportedOperationException(); }
	private void tickRemovalQueue() { throw new UnsupportedOperationException(); }
	public void removeMessage(MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	private ChatHud.RemovalQueuedMessage queueForRemoval(MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	private ChatHudLine createRemovalMarker(ChatHudLine original) { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	private void refresh() { throw new UnsupportedOperationException(); }
	public ArrayListDeque<String> getMessageHistory() { throw new UnsupportedOperationException(); }
	public void addToMessageHistory(String message) { throw new UnsupportedOperationException(); }
	public void resetScroll() { throw new UnsupportedOperationException(); }
	public void scroll(int scroll) { throw new UnsupportedOperationException(); }
	public boolean isChatFocused() { throw new UnsupportedOperationException(); }
	private int getWidth() { throw new UnsupportedOperationException(); }
	private int getHeight() { throw new UnsupportedOperationException(); }
	private double getChatScale() { throw new UnsupportedOperationException(); }
	public static int getWidth(double widthOption) { throw new UnsupportedOperationException(); }
	public static int getHeight(double heightOption) { throw new UnsupportedOperationException(); }
	public static double getDefaultUnfocusedHeight() { throw new UnsupportedOperationException(); }
	public int getVisibleLineCount() { throw new UnsupportedOperationException(); }
	private int getLineHeight() { throw new UnsupportedOperationException(); }
	public void saveDraft(String text) { throw new UnsupportedOperationException(); }
	public void discardDraft() { throw new UnsupportedOperationException(); }
	public <T extends ChatScreen>T createScreen(ChatHud.ChatMethod method, ChatScreen.Factory<T> factory) { throw new UnsupportedOperationException(); }
	public void setClientScreen(ChatHud.ChatMethod method, ChatScreen.Factory<?> factory) { throw new UnsupportedOperationException(); }
	public void setScreen() { throw new UnsupportedOperationException(); }
	public ChatScreen removeScreen() { throw new UnsupportedOperationException(); }
	public ChatHud.ChatState toChatState() { throw new UnsupportedOperationException(); }
	public void restoreChatState(ChatHud.ChatState state) { throw new UnsupportedOperationException(); }
	public interface Backend {
		void updatePose(Consumer<Matrix3x2f> transformer);
		void fill(int x1, int y1, int x2, int y2, int color);
		boolean text(int y, float opacity, OrderedText text);
		void indicator(int x1, int y1, int x2, int y2, float opacity, MessageIndicator indicator);
		void indicatorIcon(int left, int bottom, boolean forceDraw, MessageIndicator indicator, MessageIndicator.Icon icon);
	}
	public enum ChatMethod {
		MESSAGE, COMMAND;
		ChatMethod() {}
		private String replacement;
		ChatMethod(String replacement) { throw new UnsupportedOperationException(); }
		public String getReplacement() { throw new UnsupportedOperationException(); }
		public boolean shouldKeepDraft(ChatHud.Draft draft) { throw new UnsupportedOperationException(); }
	}
	public static class ChatState {
		public List<ChatHudLine> messages;
		public List<String> messageHistory;
		public List<ChatHud.RemovalQueuedMessage> removalQueue;
		public ChatState(List<ChatHudLine> messages, List<String> messageHistory, List<ChatHud.RemovalQueuedMessage> removalQueue) { throw new UnsupportedOperationException(); }
		public ChatState() {}
	}
	public record Draft(String text, ChatHud.ChatMethod chatMethod) {
	}
	static class Forwarder implements ChatHud.Backend {
		private DrawnTextConsumer drawer;
		public Forwarder(DrawnTextConsumer drawer) { throw new UnsupportedOperationException(); }
		public void updatePose(Consumer<Matrix3x2f> transformer) { throw new UnsupportedOperationException(); }
		public void fill(int x1, int y1, int x2, int y2, int color) { throw new UnsupportedOperationException(); }
		public boolean text(int y, float opacity, OrderedText text) { throw new UnsupportedOperationException(); }
		public void indicator(int x1, int y1, int x2, int y2, float opacity, MessageIndicator indicator) { throw new UnsupportedOperationException(); }
		public void indicatorIcon(int left, int bottom, boolean forceDraw, MessageIndicator indicator, MessageIndicator.Icon icon) { throw new UnsupportedOperationException(); }
		public Forwarder() {}
	}
	static class Hud implements ChatHud.Backend {
		private DrawContext context;
		private DrawnTextConsumer textConsumer;
		private DrawnTextConsumer.Transformation transformation;
		public Hud(DrawContext context) { throw new UnsupportedOperationException(); }
		public void updatePose(Consumer<Matrix3x2f> transformer) { throw new UnsupportedOperationException(); }
		public void fill(int x1, int y1, int x2, int y2, int color) { throw new UnsupportedOperationException(); }
		public boolean text(int y, float opacity, OrderedText text) { throw new UnsupportedOperationException(); }
		public void indicator(int x1, int y1, int x2, int y2, float opacity, MessageIndicator indicator) { throw new UnsupportedOperationException(); }
		public void indicatorIcon(int left, int bottom, boolean forceDraw, MessageIndicator indicator, MessageIndicator.Icon icon) { throw new UnsupportedOperationException(); }
		public Hud() {}
	}
	static class Interactable implements ChatHud.Backend, Consumer<Style> {
		private DrawContext context;
		private TextRenderer textRenderer;
		private DrawnTextConsumer drawer;
		private DrawnTextConsumer.Transformation transformation;
		private int mouseX;
		private int mouseY;
		private Vector2f untransformedOffset;
		private Style style;
		private boolean hasInsertion;
		public Interactable(DrawContext context, TextRenderer textRenderer, int mouseX, int mouseY, boolean bl) { throw new UnsupportedOperationException(); }
		private void calculateUntransformedOffset() { throw new UnsupportedOperationException(); }
		public void updatePose(Consumer<Matrix3x2f> transformer) { throw new UnsupportedOperationException(); }
		public void fill(int x1, int y1, int x2, int y2, int color) { throw new UnsupportedOperationException(); }
		public void accept(Style style) { throw new UnsupportedOperationException(); }
		public boolean text(int y, float opacity, OrderedText text) { throw new UnsupportedOperationException(); }
		private boolean isWithinBounds(int left, int top, int right, int bottom) { throw new UnsupportedOperationException(); }
		public void indicator(int x1, int y1, int x2, int y2, float opacity, MessageIndicator indicator) { throw new UnsupportedOperationException(); }
		public void indicatorIcon(int left, int bottom, boolean forceDraw, MessageIndicator indicator, MessageIndicator.Icon icon) { throw new UnsupportedOperationException(); }
		private void indicatorTooltip(MessageIndicator indicator) { throw new UnsupportedOperationException(); }
		public Interactable() {}
	}
	interface LineConsumer {
		void accept(ChatHudLine.Visible line, int y1, float opacity);
	}
	interface OpacityRule {
		public static final ChatHud.OpacityRule CONSTANT = null;
		static ChatHud.OpacityRule timeBased(int currentTick) { throw new UnsupportedOperationException(); }
		float calculate(ChatHudLine.Visible line);
	}
	record RemovalQueuedMessage(MessageSignatureData signature, int deletableAfter) {
	}
	public ChatHud() {}
}
