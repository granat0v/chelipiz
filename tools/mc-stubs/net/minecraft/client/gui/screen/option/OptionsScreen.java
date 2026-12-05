package net.minecraft.client.gui.screen.option;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.option.GameOptions;
import net.minecraft.network.packet.c2s.play.UpdateDifficultyC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateDifficultyLockC2SPacket;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.world.Difficulty;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public class OptionsScreen extends Screen {
	private static Text TITLE_TEXT;
	private static Text SKIN_CUSTOMIZATION_TEXT;
	private static Text SOUNDS_TEXT;
	private static Text VIDEO_TEXT;
	public static Text CONTROL_TEXT;
	private static Text LANGUAGE_TEXT;
	private static Text CHAT_TEXT;
	private static Text RESOURCE_PACK_TEXT;
	private static Text ACCESSIBILITY_TEXT;
	private static Text TELEMETRY_TEXT;
	private static Tooltip TELEMETRY_DISABLED_TOOLTIP;
	private static Text CREDITS_AND_ATTRIBUTION_TEXT;
	private static int DIFFICULTY_BUTTON_WIDTH;
	private static int DIFFICULTY_BUTTON_HEIGHT;
	private ThreePartsLayoutWidget layout;
	private Screen parent;
	private GameOptions settings;
	private CyclingButtonWidget<Difficulty> difficultyButton;
	private LockButtonWidget lockDifficultyButton;
	public OptionsScreen(Screen parent, GameOptions gameOptions) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void refreshResourcePacks(ResourcePackManager resourcePackManager) { throw new UnsupportedOperationException(); }
	private Widget createTopRightButton() { throw new UnsupportedOperationException(); }
	public static CyclingButtonWidget<Difficulty> createDifficultyButtonWidget(int x, int y, String translationKey, MinecraftClient client) { throw new UnsupportedOperationException(); }
	private void lockDifficulty(boolean difficultyLocked) { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	private ButtonWidget createButton(Text message, Supplier<Screen> screenSupplier) { throw new UnsupportedOperationException(); }
	public OptionsScreen() {}
}
