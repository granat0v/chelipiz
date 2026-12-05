package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.navigation.Navigable;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import org.jspecify.annotations.Nullable;

public interface Element extends Navigable {
	default void mouseMoved(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	default boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	default boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	default boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	default boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	default boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	default boolean keyReleased(KeyInput input) { throw new UnsupportedOperationException(); }
	default boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	default GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	default boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	void setFocused(boolean focused);
	boolean isFocused();
	default boolean isClickable() { throw new UnsupportedOperationException(); }
	default GuiNavigationPath getFocusedPath() { throw new UnsupportedOperationException(); }
	default ScreenRect getNavigationFocus() { throw new UnsupportedOperationException(); }
	default ScreenRect getBorder(NavigationDirection direction) { throw new UnsupportedOperationException(); }
}
