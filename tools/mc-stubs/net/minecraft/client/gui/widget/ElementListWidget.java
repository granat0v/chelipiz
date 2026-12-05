package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ParentElement;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.navigation.NavigationAxis;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;

public abstract class ElementListWidget<E extends ElementListWidget.Entry<E>> extends EntryListWidget<E> {
	public ElementListWidget(MinecraftClient client, int width, int height, int y, int itemHeight) { throw new UnsupportedOperationException(); }
	public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	public void setFocused(Element focused) { throw new UnsupportedOperationException(); }
	public Selectable.SelectionType getType() { throw new UnsupportedOperationException(); }
	protected boolean isEntrySelectionAllowed() { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public abstract static class Entry<E extends ElementListWidget.Entry<E>> extends EntryListWidget.Entry<E> implements ParentElement {
		private Element focused;
		private Selectable focusedSelectable;
		private boolean dragging;
		public boolean isDragging() { throw new UnsupportedOperationException(); }
		public void setDragging(boolean dragging) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public void setFocused(Element focused) { throw new UnsupportedOperationException(); }
		public Element getFocused() { throw new UnsupportedOperationException(); }
		public GuiNavigationPath getNavigationPath(GuiNavigation navigation, int index) { throw new UnsupportedOperationException(); }
		public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
		public abstract List<? extends Selectable> selectableChildren();
		void appendNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	}
	public ElementListWidget() {}
}
