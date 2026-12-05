package net.minecraft.client.gui.screen.option;

import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.text.Text;
import net.minecraft.util.Nullables;
import net.minecraft.world.Difficulty;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class OnlineOptionsScreen extends GameOptionsScreen {
	private static Text TITLE_TEXT;
	private SimpleOption<Unit> difficulty;
	public OnlineOptionsScreen(Screen parent, GameOptions gameOptions) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private SimpleOption<?>[] collectOptions(GameOptions gameOptions, MinecraftClient client) { throw new UnsupportedOperationException(); }
	protected void addOptions() { throw new UnsupportedOperationException(); }
	public OnlineOptionsScreen() {}
}
