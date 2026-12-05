package net.minecraft.client.gui.screen.option;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ElementListWidget;
import net.minecraft.client.gui.widget.NarratedMultilineTextWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.apache.commons.lang3.ArrayUtils;
import java.util.Arrays;
import java.util.List;

public class ControlsListWidget extends ElementListWidget<ControlsListWidget.Entry> {
	private static int ENTRY_HEIGHT;
	public KeybindsScreen parent;
	private int maxKeyNameLength;
	public ControlsListWidget(KeybindsScreen parent, MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	public void updateChildren() { throw new UnsupportedOperationException(); }
	public int getRowWidth() { throw new UnsupportedOperationException(); }
	public class CategoryEntry extends ControlsListWidget.Entry {
		private NarratedMultilineTextWidget categoryLabel;
		public CategoryEntry(KeyBinding.Category category) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		protected void update() { throw new UnsupportedOperationException(); }
		public CategoryEntry() {}
	}
	public abstract static class Entry extends ElementListWidget.Entry<ControlsListWidget.Entry> {
		abstract void update();
	}
	public class KeyBindingEntry extends ControlsListWidget.Entry {
		private static Text RESET_TEXT;
		private static int RESET_BUTTON_MARGIN;
		private static int DUPLICATE_MARKER_WIDTH;
		private static int DUPLICATE_MARKER_OFFSET_X;
		private static int COLOR_DUPLICATE_MARKER;
		private KeyBinding binding;
		private Text bindingName;
		private ButtonWidget editButton;
		private ButtonWidget resetButton;
		private boolean duplicate;
		public KeyBindingEntry(KeyBinding binding, Text bindingName) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public List<? extends Element> children() { throw new UnsupportedOperationException(); }
		public List<? extends Selectable> selectableChildren() { throw new UnsupportedOperationException(); }
		protected void update() { throw new UnsupportedOperationException(); }
		public KeyBindingEntry() {}
	}
	public ControlsListWidget() {}
}
