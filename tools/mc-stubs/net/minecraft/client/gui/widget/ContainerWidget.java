package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ParentElement;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public abstract class ContainerWidget extends ScrollableWidget implements ParentElement {
	private Element focusedElement;
	private boolean dragging;
	public ContainerWidget(int i, int j, int k, int l, Text text) { throw new UnsupportedOperationException(); }
	public final boolean isDragging() { throw new UnsupportedOperationException(); }
	public final void setDragging(boolean dragging) { throw new UnsupportedOperationException(); }
	public Element getFocused() { throw new UnsupportedOperationException(); }
	public void setFocused(Element focused) { throw new UnsupportedOperationException(); }
	public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean isFocused() { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public ContainerWidget() {}
}
