package net.minecraft.client.gui.screen.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

class WorldScreenOptionGrid {
	private static int BUTTON_WIDTH;
	private List<WorldScreenOptionGrid.Option> options;
	private LayoutWidget layout;
	public WorldScreenOptionGrid(List<WorldScreenOptionGrid.Option> options, LayoutWidget layout) { throw new UnsupportedOperationException(); }
	public LayoutWidget getLayout() { throw new UnsupportedOperationException(); }
	public void refresh() { throw new UnsupportedOperationException(); }
	public static WorldScreenOptionGrid.Builder builder(int width) { throw new UnsupportedOperationException(); }
	public static class Builder {
		public int width;
		private List<WorldScreenOptionGrid.OptionBuilder> options;
		public int marginLeft;
		public int rowSpacing;
		public int rows;
		public Optional<WorldScreenOptionGrid.TooltipBoxDisplay> tooltipBoxDisplay;
		public Builder(int width) { throw new UnsupportedOperationException(); }
		void incrementRows() { throw new UnsupportedOperationException(); }
		public WorldScreenOptionGrid.OptionBuilder add(Text text, BooleanSupplier getter, Consumer<Boolean> setter) { throw new UnsupportedOperationException(); }
		public WorldScreenOptionGrid.Builder marginLeft(int marginLeft) { throw new UnsupportedOperationException(); }
		public WorldScreenOptionGrid.Builder setRowSpacing(int rowSpacing) { throw new UnsupportedOperationException(); }
		public WorldScreenOptionGrid build() { throw new UnsupportedOperationException(); }
		public WorldScreenOptionGrid.Builder withTooltipBox(int maxInfoRows, boolean alwaysMaxHeight) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	record Option(CyclingButtonWidget<Boolean> button, BooleanSupplier getter, BooleanSupplier toggleable) {
		public void refresh() { throw new UnsupportedOperationException(); }
	}
	public static class OptionBuilder {
		private Text text;
		private BooleanSupplier getter;
		private Consumer<Boolean> setter;
		private Text tooltip;
		private BooleanSupplier toggleable;
		private int buttonWidth;
		public OptionBuilder(Text text, BooleanSupplier getter, Consumer<Boolean> setter, int buttonWidth) { throw new UnsupportedOperationException(); }
		public WorldScreenOptionGrid.OptionBuilder toggleable(BooleanSupplier toggleable) { throw new UnsupportedOperationException(); }
		public WorldScreenOptionGrid.OptionBuilder tooltip(Text tooltip) { throw new UnsupportedOperationException(); }
		WorldScreenOptionGrid.Option build(WorldScreenOptionGrid.Builder gridBuilder, GridWidget gridWidget, int row) { throw new UnsupportedOperationException(); }
		public OptionBuilder() {}
	}
	record TooltipBoxDisplay(int maxInfoRows, boolean alwaysMaxHeight) {
	}
	public WorldScreenOptionGrid() {}
}
