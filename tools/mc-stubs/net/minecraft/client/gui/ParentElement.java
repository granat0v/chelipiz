package net.minecraft.client.gui;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.navigation.NavigationAxis;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import org.joml.Vector2i;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public interface ParentElement extends Element {
	List<? extends Element> children();
	default Optional<Element> hoveredElement(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	default boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	default boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	default boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	boolean isDragging();
	void setDragging(boolean dragging);
	default boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	default boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	default boolean keyReleased(KeyInput input) { throw new UnsupportedOperationException(); }
	default boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	Element getFocused();
	void setFocused(Element focused);
	default void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	default boolean isFocused() { throw new UnsupportedOperationException(); }
	default GuiNavigationPath getFocusedPath() { throw new UnsupportedOperationException(); }
	default GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	private GuiNavigationPath computeNavigationPath(GuiNavigation.Tab navigation) { throw new UnsupportedOperationException(); }
	private GuiNavigationPath computeNavigationPath(GuiNavigation.Arrow navigation) { throw new UnsupportedOperationException(); }
	private GuiNavigationPath computeChildPath(ScreenRect focus, NavigationDirection direction, Element focused, GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	private GuiNavigationPath computeInitialChildPath(ScreenRect focus, NavigationDirection direction, Element focused, GuiNavigation navigation) { throw new UnsupportedOperationException(); }
}
