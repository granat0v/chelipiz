package net.minecraft.client.gui.navigation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ParentElement;
import org.jspecify.annotations.Nullable;

public interface GuiNavigationPath {
	static GuiNavigationPath of(Element leaf) { throw new UnsupportedOperationException(); }
	static GuiNavigationPath of(ParentElement element, GuiNavigationPath childPath) { throw new UnsupportedOperationException(); }
	static GuiNavigationPath of(Element leaf, ParentElement... elements) { throw new UnsupportedOperationException(); }
	Element component();
	void setFocused(boolean focused);
	public record IntermediaryNode(ParentElement component, GuiNavigationPath childPath) implements GuiNavigationPath {
		public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	}
	public record Leaf(Element component) implements GuiNavigationPath {
		public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	}
}
