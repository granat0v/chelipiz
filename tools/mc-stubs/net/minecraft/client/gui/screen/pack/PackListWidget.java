package net.minecraft.client.gui.screen.pack;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.widget.AlwaysSelectedEntryListWidget;
import net.minecraft.client.gui.widget.MultilineTextWidget;
import net.minecraft.client.gui.widget.SquareWidgetEntry;
import net.minecraft.client.gui.widget.TextWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.resource.ResourcePackCompatibility;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.stream.Stream;

public class PackListWidget extends AlwaysSelectedEntryListWidget<PackListWidget.Entry> {
	static Identifier SELECT_HIGHLIGHTED_TEXTURE;
	static Identifier SELECT_TEXTURE;
	static Identifier UNSELECT_HIGHLIGHTED_TEXTURE;
	static Identifier UNSELECT_TEXTURE;
	static Identifier MOVE_UP_HIGHLIGHTED_TEXTURE;
	static Identifier MOVE_UP_TEXTURE;
	static Identifier MOVE_DOWN_HIGHLIGHTED_TEXTURE;
	static Identifier MOVE_DOWN_TEXTURE;
	static Text INCOMPATIBLE;
	static Text INCOMPATIBLE_CONFIRM;
	private static int SCROLLBAR_WIDTH;
	private Text title;
	public PackScreen screen;
	public PackListWidget(MinecraftClient client, PackScreen screen, int width, int height, Text title) { throw new UnsupportedOperationException(); }
	public int getRowWidth() { throw new UnsupportedOperationException(); }
	protected int getScrollbarX() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void set(Stream<ResourcePackOrganizer.Pack> packs, ResourcePackOrganizer.AbstractPack focused) { throw new UnsupportedOperationException(); }
	public abstract class Entry extends AlwaysSelectedEntryListWidget.Entry<PackListWidget.Entry> {
		public int getWidth() { throw new UnsupportedOperationException(); }
		public abstract String getName();
	}
	public class HeaderEntry extends PackListWidget.Entry {
		private TextRenderer textRenderer;
		private Text text;
		public HeaderEntry(TextRenderer textRenderer, Text text) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public HeaderEntry() {}
	}
	public class ResourcePackEntry extends PackListWidget.Entry implements SquareWidgetEntry {
		private static int ENTRY_WIDTH;
		public static int ICON_SIZE;
		private static int COLOR_INCOMPATIBLE_BG;
		private static int COLOR_HOVER_OVERLAY;
		private static int COLOR_DESCRIPTION_TEXT;
		private PackListWidget widget;
		protected MinecraftClient client;
		private ResourcePackOrganizer.Pack pack;
		private TextWidget nameWidget;
		private MultilineTextWidget descriptionWidget;
		public ResourcePackEntry(MinecraftClient client, PackListWidget widget, ResourcePackOrganizer.Pack pack) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		private boolean isSelectable() { throw new UnsupportedOperationException(); }
		public void toggle() { throw new UnsupportedOperationException(); }
		private void moveTowardStart() { throw new UnsupportedOperationException(); }
		private void moveTowardEnd() { throw new UnsupportedOperationException(); }
		private void enable() { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public boolean isClickable() { throw new UnsupportedOperationException(); }
		public ResourcePackEntry() {}
	}
	public PackListWidget() {}
}
