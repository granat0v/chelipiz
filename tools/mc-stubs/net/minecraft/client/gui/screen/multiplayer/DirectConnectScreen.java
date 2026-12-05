package net.minecraft.client.gui.screen.multiplayer;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class DirectConnectScreen extends Screen {
	private static Text ENTER_IP_TEXT;
	private static int FIELD_WIDTH;
	private static int FIELD_HEIGHT;
	private static int ADDRESS_MAX_LENGTH;
	private static int TITLE_Y;
	private static int LABEL_Y;
	private static int FIELD_Y;
	private static int CONNECT_BUTTON_Y_OFFSET;
	private static int CANCEL_BUTTON_Y_OFFSET;
	private static int TEXT_COLOR_LABEL;
	private ButtonWidget selectServerButton;
	private ServerInfo serverEntry;
	private TextFieldWidget addressField;
	private BooleanConsumer callback;
	private Screen parent;
	public DirectConnectScreen(Screen parent, BooleanConsumer callback, ServerInfo server) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	private void saveAndClose() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	private void onAddressFieldChanged() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public DirectConnectScreen() {}
}
