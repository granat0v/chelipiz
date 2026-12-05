package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.network.ClientConnection;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class ReconfiguringScreen extends Screen {
	private static int DISCONNECT_BUTTON_ACTIVATION_TICK;
	private ClientConnection connection;
	private DirectionalLayoutWidget layout;
	private ButtonWidget disconnectButton;
	private int tick;
	public ReconfiguringScreen(Text title, ClientConnection connection) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ReconfiguringScreen() {}
}
