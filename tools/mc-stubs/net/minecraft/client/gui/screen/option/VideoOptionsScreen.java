package net.minecraft.client.gui.screen.option;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.GraphicsWarningScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.option.TextureFilteringMode;
import net.minecraft.client.resource.VideoWarningManager;
import net.minecraft.client.util.Monitor;
import net.minecraft.client.util.VideoMode;
import net.minecraft.client.util.Window;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.List;
import java.util.Optional;

public class VideoOptionsScreen extends GameOptionsScreen {
	private static Text TITLE_TEXT;
	private static Text IMPROVED_TRANSPARENCY_TEXT;
	private static Text GRAPHICS_WARNING_MESSAGE_TEXT;
	private static Text GRAPHICS_WARNING_TITLE_TEXT;
	private static Text GRAPHICS_WARNING_ACCEPT_TEXT;
	private static Text GRAPHICS_WARNING_CANCEL_TEXT;
	private static Text DISPLAY_HEADER_TEXT;
	private static Text QUALITY_HEADER_TEXT;
	private static Text INTERFACE_HEADER_TEXT;
	private static int DEFAULT_RESOLUTION_INDEX;
	private VideoWarningManager warningManager;
	private int mipmapLevels;
	private int maxAnisotropy;
	private TextureFilteringMode initialTextureFiltering;
	private static SimpleOption<?>[] getQualityOptions(GameOptions options) { throw new UnsupportedOperationException(); }
	private static SimpleOption<?>[] getDisplayOptions(GameOptions options) { throw new UnsupportedOperationException(); }
	private static SimpleOption<?>[] getInterfaceOptions(GameOptions options) { throw new UnsupportedOperationException(); }
	public VideoOptionsScreen(Screen parent, MinecraftClient client, GameOptions gameOptions) { throw new UnsupportedOperationException(); }
	protected void addOptions() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) { throw new UnsupportedOperationException(); }
	public void updateFullscreenButtonValue(boolean fullscreen) { throw new UnsupportedOperationException(); }
	public void updateImprovedTransparencyButtonValue() { throw new UnsupportedOperationException(); }
	public VideoOptionsScreen() {}
}
