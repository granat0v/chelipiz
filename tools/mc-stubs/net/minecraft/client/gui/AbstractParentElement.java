package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;

public abstract class AbstractParentElement implements ParentElement {
	private Element focused;
	private boolean dragging;
	public final boolean isDragging() { throw new UnsupportedOperationException(); }
	public final void setDragging(boolean dragging) { throw new UnsupportedOperationException(); }
	public Element getFocused() { throw new UnsupportedOperationException(); }
	public void setFocused(Element focused) { throw new UnsupportedOperationException(); }
}
