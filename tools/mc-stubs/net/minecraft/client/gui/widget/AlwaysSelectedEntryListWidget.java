package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.Narratable;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public abstract class AlwaysSelectedEntryListWidget<E extends AlwaysSelectedEntryListWidget.Entry<E>> extends EntryListWidget<E> {
	private static Text SELECTION_USAGE_TEXT;
	public AlwaysSelectedEntryListWidget(MinecraftClient client, int width, int height, int y, int itemHeight) { throw new UnsupportedOperationException(); }
	public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public abstract static class Entry<E extends AlwaysSelectedEntryListWidget.Entry<E>> extends EntryListWidget.Entry<E> implements Narratable {
		public abstract Text getNarration();
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public void appendNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	}
	public AlwaysSelectedEntryListWidget() {}
}
