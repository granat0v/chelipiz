package net.minecraft.client.gui.tab;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Consumer;

public class TabManager {
	private static float CLICK_SOUND_PITCH;
	private Consumer<ClickableWidget> tabLoadWidgetConsumer;
	private Consumer<ClickableWidget> tabUnloadWidgetConsumer;
	private Consumer<Tab> tabLoadTabConsumer;
	private Consumer<Tab> tabUnloadTabConsumer;
	private Tab currentTab;
	private ScreenRect tabArea;
	public TabManager(Consumer<ClickableWidget> tabLoadWidgetConsumer, Consumer<ClickableWidget> tabUnloadWidgetConsumer) { throw new UnsupportedOperationException(); }
	public TabManager(Consumer<ClickableWidget> tabLoadWidgetConsumer, Consumer<ClickableWidget> tabUnloadWidgetConsumer, Consumer<Tab> tabLoadTabConsumer, Consumer<Tab> tabUnloadTabConsumer) { throw new UnsupportedOperationException(); }
	public void setTabArea(ScreenRect tabArea) { throw new UnsupportedOperationException(); }
	public void setCurrentTab(Tab tab, boolean clickSound) { throw new UnsupportedOperationException(); }
	public Tab getCurrentTab() { throw new UnsupportedOperationException(); }
	public TabManager() {}
}
