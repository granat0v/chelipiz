package net.minecraft.client.realms.gui.screen;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.WorldTemplate;
import net.minecraft.client.realms.dto.WorldTemplatePaginatedList;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.util.RealmsTextureManager;
import net.minecraft.client.realms.util.TextRenderingUtils;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Urls;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class RealmsSelectWorldTemplateScreen extends RealmsScreen {
	static Logger LOGGER;
	static Identifier SLOT_FRAME_TEXTURE;
	private static Text SELECT_TEXT;
	private static Text TRAILER_TEXT;
	private static Text PUBLISHER_TEXT;
	private static int BUTTON_WIDTH;
	public ThreePartsLayoutWidget layout;
	public Consumer<WorldTemplate> callback;
	public RealmsSelectWorldTemplateScreen.WorldTemplateObjectSelectionList templateList;
	private RealmsServer.WorldType worldType;
	private List<Text> headerTexts;
	private ButtonWidget selectButton;
	private ButtonWidget trailerButton;
	private ButtonWidget publisherButton;
	public WorldTemplate selectedTemplate;
	public String currentLink;
	public List<TextRenderingUtils.Line> noTemplatesMessage;
	public RealmsSelectWorldTemplateScreen(Text title, Consumer<WorldTemplate> callback, RealmsServer.WorldType worldType, WorldTemplatePaginatedList worldTemplatePaginatedList) { throw new UnsupportedOperationException(); }
	public RealmsSelectWorldTemplateScreen(Text title, Consumer<WorldTemplate> callback, RealmsServer.WorldType worldType, WorldTemplatePaginatedList templateList, List<Text> list) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	void updateButtonStates() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void selectTemplate() { throw new UnsupportedOperationException(); }
	private void onTrailer() { throw new UnsupportedOperationException(); }
	private void onPublish() { throw new UnsupportedOperationException(); }
	private void setPagination(WorldTemplatePaginatedList templateList) { throw new UnsupportedOperationException(); }
	Either<WorldTemplatePaginatedList, Exception> fetchWorldTemplates(WorldTemplatePaginatedList templateList, RealmsClient realms) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void renderMessages(DrawContext context, int x, int y, List<TextRenderingUtils.Line> messages) { throw new UnsupportedOperationException(); }
	class WorldTemplateObjectSelectionList extends AlwaysSelectedEntryListWidget<RealmsSelectWorldTemplateScreen.WorldTemplateObjectSelectionListEntry> {
		public WorldTemplateObjectSelectionList() { throw new UnsupportedOperationException(); }
		public WorldTemplateObjectSelectionList(Iterable<WorldTemplate> templates) { throw new UnsupportedOperationException(); }
		public void addEntry(WorldTemplate template) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public void setSelected(RealmsSelectWorldTemplateScreen.WorldTemplateObjectSelectionListEntry worldTemplateObjectSelectionListEntry) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public List<WorldTemplate> getValues() { throw new UnsupportedOperationException(); }
	}
	class WorldTemplateObjectSelectionListEntry extends AlwaysSelectedEntryListWidget.Entry<RealmsSelectWorldTemplateScreen.WorldTemplateObjectSelectionListEntry> {
		private static ButtonTextures LINK_TEXTURES;
		private static ButtonTextures VIDEO_LINK_TEXTURES;
		private static Text INFO_TOOLTIP_TEXT;
		private static Text TRAILER_TOOLTIP_TEXT;
		public WorldTemplate mTemplate;
		private TexturedButtonWidget infoButton;
		private TexturedButtonWidget trailerButton;
		public WorldTemplateObjectSelectionListEntry(WorldTemplate template) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public WorldTemplateObjectSelectionListEntry() {}
	}
	public RealmsSelectWorldTemplateScreen() {}
}
