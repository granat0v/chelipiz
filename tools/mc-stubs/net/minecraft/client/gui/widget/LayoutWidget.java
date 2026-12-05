package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.function.Consumer;

public interface LayoutWidget extends Widget {
	void forEachElement(Consumer<Widget> consumer);
	default void forEachChild(Consumer<ClickableWidget> consumer) { throw new UnsupportedOperationException(); }
	default void refreshPositions() { throw new UnsupportedOperationException(); }
}
