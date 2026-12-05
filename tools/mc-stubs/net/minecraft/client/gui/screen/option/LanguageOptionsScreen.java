package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.resource.language.LanguageDefinition;
import net.minecraft.client.resource.language.LanguageManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Locale;
import java.util.SortedMap;

public class LanguageOptionsScreen extends GameOptionsScreen {
	private static Text LANGUAGE_WARNING_TEXT;
	private static int LIST_HEIGHT;
	private static Text SEARCH_TEXT;
	private static int SEARCH_FIELD_HEIGHT;
	private static int HEADER_HEIGHT;
	public LanguageManager languageManager;
	private LanguageOptionsScreen.LanguageSelectionListWidget languageSelectionList;
	private TextFieldWidget searchBox;
	public LanguageOptionsScreen(Screen parent, GameOptions options, LanguageManager languageManager) { throw new UnsupportedOperationException(); }
	protected void initHeader() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	protected void initBody() { throw new UnsupportedOperationException(); }
	protected void addOptions() { throw new UnsupportedOperationException(); }
	protected void initFooter() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	void onDone() { throw new UnsupportedOperationException(); }
	protected boolean allowRotatingPanorama() { throw new UnsupportedOperationException(); }
	class LanguageSelectionListWidget extends AlwaysSelectedEntryListWidget<LanguageOptionsScreen.LanguageSelectionListWidget.LanguageEntry> {
		public LanguageSelectionListWidget(MinecraftClient client) { throw new UnsupportedOperationException(); }
		void setSearch(String search) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		public class LanguageEntry extends AlwaysSelectedEntryListWidget.Entry<LanguageOptionsScreen.LanguageSelectionListWidget.LanguageEntry> {
			public String languageCode;
			private Text languageDisplayText;
			public LanguageEntry(String languageCode, LanguageDefinition languageDefinition) { throw new UnsupportedOperationException(); }
			public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
			public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
			public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
			private void onPressed() { throw new UnsupportedOperationException(); }
			public Text getNarration() { throw new UnsupportedOperationException(); }
			public LanguageEntry() {}
		}
		public LanguageSelectionListWidget() {}
	}
	public LanguageOptionsScreen() {}
}
