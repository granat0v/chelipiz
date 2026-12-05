package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.GameOptions;
import net.minecraft.screen.ScreenTexts;

public abstract class OptionSliderWidget extends SliderWidget {
	protected GameOptions options;
	public OptionSliderWidget(GameOptions options, int x, int y, int width, int height, double value) { throw new UnsupportedOperationException(); }
	public OptionSliderWidget() {}
}
