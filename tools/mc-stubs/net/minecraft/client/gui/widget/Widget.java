package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import java.util.function.Consumer;

public interface Widget {
	void setX(int x);
	void setY(int y);
	int getX();
	int getY();
	int getWidth();
	int getHeight();
	default ScreenRect getNavigationFocus() { throw new UnsupportedOperationException(); }
	default void setPosition(int x, int y) { throw new UnsupportedOperationException(); }
	void forEachChild(Consumer<ClickableWidget> consumer);
}
