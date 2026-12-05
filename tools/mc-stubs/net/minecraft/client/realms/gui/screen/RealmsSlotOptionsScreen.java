package net.minecraft.client.realms.gui.screen;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.realms.RealmsLabel;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.RealmsSlot;
import net.minecraft.client.realms.dto.RealmsWorldOptions;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import java.util.List;
import java.util.function.Consumer;

public class RealmsSlotOptionsScreen extends RealmsScreen {
	private static int MIN_DIFFICULTY;
	public static List<Difficulty> DIFFICULTIES;
	private static int DEFAULT_DIFFICULTY;
	public static List<GameMode> GAME_MODES;
	private static Text EDIT_SLOT_NAME;
	static Text SPAWN_PROTECTION;
	private TextFieldWidget nameEdit;
	protected RealmsConfigureWorldScreen parent;
	private int column1_x;
	private int column2_x;
	private RealmsSlot slot;
	private RealmsServer.WorldType worldType;
	private Difficulty difficulty;
	private GameMode gameMode;
	private String defaultSlotName;
	private String slotName;
	public int spawnProtection;
	private boolean forceGameMode;
	public RealmsSlotOptionsScreen.SettingsSlider spawnProtectionButton;
	public RealmsSlotOptionsScreen(RealmsConfigureWorldScreen parent, RealmsSlot slot, RealmsServer.WorldType worldType, int activeSlot) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private static <T>T get(List<T> list, int index, int fallbackIndex) { throw new UnsupportedOperationException(); }
	private static <T>int indexOf(List<T> list, T value, int fallbackIndex) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	private CyclingButtonWidget.UpdateCallback<Boolean> getSpawnToggleButtonCallback(Text text, Consumer<Boolean> valueSetter) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void setSlotName(String slotName) { throw new UnsupportedOperationException(); }
	private void saveSettings() { throw new UnsupportedOperationException(); }
	class SettingsSlider extends SliderWidget {
		private double min;
		private double max;
		public SettingsSlider(int x, int y, int width, int value, float min, float max) { throw new UnsupportedOperationException(); }
		public void applyValue() { throw new UnsupportedOperationException(); }
		protected void updateMessage() { throw new UnsupportedOperationException(); }
		public SettingsSlider() {}
	}
	public RealmsSlotOptionsScreen() {}
}
