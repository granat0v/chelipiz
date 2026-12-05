package net.minecraft.client.gui.screen;

import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.ParsedArgument;
import com.mojang.brigadier.context.SuggestionContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientCommandSource;
import net.minecraft.client.util.math.Rect2i;
import net.minecraft.command.CommandSource;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class ChatInputSuggestor {
	private static Pattern WHITESPACE_PATTERN;
	private static Style ERROR_STYLE;
	private static Style INFO_STYLE;
	private static int SUGGESTION_TEXT_COLOR;
	private static int SUGGESTION_LINE_HEIGHT;
	private static int NON_CHAT_Y_OFFSET;
	private static List<Style> HIGHLIGHT_STYLES;
	public MinecraftClient client;
	private Screen owner;
	public TextFieldWidget textField;
	public TextRenderer textRenderer;
	private boolean slashOptional;
	private boolean suggestingWhenEmpty;
	public int inWindowIndexOffset;
	public int maxSuggestionSize;
	public boolean chatScreenSized;
	public int color;
	private List<OrderedText> messages;
	private int x;
	private int width;
	private ParseResults<ClientCommandSource> parse;
	private CompletableFuture<Suggestions> pendingSuggestions;
	private ChatInputSuggestor.SuggestionWindow window;
	private boolean windowActive;
	public boolean completingSuggestions;
	private boolean canLeave;
	public ChatInputSuggestor(MinecraftClient client, Screen owner, TextFieldWidget textField, TextRenderer textRenderer, boolean slashOptional, boolean suggestingWhenEmpty, int inWindowIndexOffset, int maxSuggestionSize, boolean chatScreenSized, int color) { throw new UnsupportedOperationException(); }
	public void setWindowActive(boolean windowActive) { throw new UnsupportedOperationException(); }
	public void setCanLeave(boolean canLeave) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double amount) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click) { throw new UnsupportedOperationException(); }
	public void show(boolean narrateFirstSuggestion) { throw new UnsupportedOperationException(); }
	public boolean isOpen() { throw new UnsupportedOperationException(); }
	public Text getSuggestionUsageNarrationText() { throw new UnsupportedOperationException(); }
	public void clearWindow() { throw new UnsupportedOperationException(); }
	private List<Suggestion> sortSuggestions(Suggestions suggestions) { throw new UnsupportedOperationException(); }
	public void refresh() { throw new UnsupportedOperationException(); }
	private static int getStartOfCurrentWord(String input) { throw new UnsupportedOperationException(); }
	private static OrderedText formatException(CommandSyntaxException exception) { throw new UnsupportedOperationException(); }
	private void showCommandSuggestions() { throw new UnsupportedOperationException(); }
	private boolean showUsages(Formatting formatting) { throw new UnsupportedOperationException(); }
	private OrderedText provideRenderText(String original, int firstCharacterIndex) { throw new UnsupportedOperationException(); }
	static String getSuggestionSuffix(String original, String suggestion) { throw new UnsupportedOperationException(); }
	private static OrderedText highlight(ParseResults<ClientCommandSource> parse, String original, int firstCharacterIndex) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public boolean tryRenderWindow(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void renderMessages(DrawContext context) { throw new UnsupportedOperationException(); }
	public Text getNarration() { throw new UnsupportedOperationException(); }
	public class SuggestionWindow {
		private Rect2i area;
		private String typedText;
		private List<Suggestion> suggestions;
		private int inWindowIndex;
		private int selection;
		private Vec2f mouse;
		public boolean completed;
		private int lastNarrationIndex;
		public SuggestionWindow(int x, int y, int width, List<Suggestion> suggestions, boolean narrateFirstSuggestion) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(int x, int y) { throw new UnsupportedOperationException(); }
		public boolean mouseScrolled(double amount) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public void scroll(int offset) { throw new UnsupportedOperationException(); }
		public void select(int index) { throw new UnsupportedOperationException(); }
		public void complete() { throw new UnsupportedOperationException(); }
		Text getNarration() { throw new UnsupportedOperationException(); }
		public SuggestionWindow() {}
	}
	public ChatInputSuggestor() {}
}
