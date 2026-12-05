package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import java.util.Arrays;

public class SoundOptionsScreen extends GameOptionsScreen {
	private static Text TITLE_TEXT;
	public SoundOptionsScreen(Screen parent, GameOptions options) { throw new UnsupportedOperationException(); }
	protected void addOptions() { throw new UnsupportedOperationException(); }
	private SimpleOption<?>[] getVolumeOptions() { throw new UnsupportedOperationException(); }
	public SoundOptionsScreen() {}
}
