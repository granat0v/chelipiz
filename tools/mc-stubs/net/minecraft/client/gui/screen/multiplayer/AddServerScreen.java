package net.minecraft.client.gui.screen.multiplayer;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class AddServerScreen extends Screen {
	private static Text ENTER_NAME_TEXT;
	private static Text ENTER_IP_TEXT;
	private static Text DEFAULT_SERVER_NAME;
	private static int FIELD_WIDTH;
	private static int FIELD_HEIGHT;
	private static int ADDRESS_MAX_LENGTH;
	private static int TITLE_Y;
	private static int NAME_FIELD_Y;
	private static int ADDRESS_FIELD_Y;
	private static int NAME_LABEL_Y;
	private static int ADDRESS_LABEL_Y;
	private static int RESOURCE_PACK_BUTTON_Y_OFFSET;
	private static int DONE_BUTTON_Y_OFFSET;
	private static int CANCEL_BUTTON_Y_OFFSET;
	private static int TEXT_COLOR_LABEL;
	private static int TEXT_COLOR_WHITE;
	private ButtonWidget addButton;
	private BooleanConsumer callback;
	private ServerInfo server;
	private TextFieldWidget addressField;
	private TextFieldWidget serverNameField;
	private Screen parent;
	public AddServerScreen(Screen parent, Text text, BooleanConsumer booleanConsumer, ServerInfo serverInfo) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	private void addAndClose() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void updateAddButton() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public AddServerScreen() {}
}
