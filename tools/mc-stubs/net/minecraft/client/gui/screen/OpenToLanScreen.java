package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.command.PublishCommand;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.text.Text;
import net.minecraft.util.NetworkUtils;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;

public class OpenToLanScreen extends Screen {
	private static int MIN_PORT;
	private static int MAX_PORT;
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int GAME_MODE_BUTTON_X_OFFSET;
	private static int COMMANDS_BUTTON_X_OFFSET;
	private static int GAME_MODE_BUTTON_Y;
	private static int PORT_FIELD_Y;
	private static int BOTTOM_BUTTON_Y_OFFSET;
	private static int TITLE_Y;
	private static int OTHER_PLAYERS_Y;
	private static int PORT_LABEL_Y;
	private static int PORT_FIELD_WIDTH;
	private static int PORT_FIELD_X_OFFSET;
	private static int COLOR_VALID;
	private static int COLOR_INVALID;
	private static Text ALLOW_COMMANDS_TEXT;
	private static Text GAME_MODE_TEXT;
	private static Text OTHER_PLAYERS_TEXT;
	private static Text PORT_TEXT;
	private static Text UNAVAILABLE_PORT_TEXT;
	private static Text INVALID_PORT_TEXT;
	private Screen parent;
	private GameMode gameMode;
	private boolean allowCommands;
	private int port;
	private TextFieldWidget portField;
	public OpenToLanScreen(Screen parent) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private Text updatePort(String portText) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public OpenToLanScreen() {}
}
