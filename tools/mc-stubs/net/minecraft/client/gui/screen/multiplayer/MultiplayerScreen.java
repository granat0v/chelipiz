package net.minecraft.client.gui.screen.multiplayer;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.*;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;

public class MultiplayerScreen extends Screen {
	private static Logger LOGGER;
	private static int WIDE_BUTTON_WIDTH;
	private static int NARROW_BUTTON_WIDTH;
	private static int KEY_F5;
	private static int SERVER_ENTRY_HEIGHT;
	private ThreePartsLayoutWidget layout;
	private MultiplayerServerListPinger serverListPinger;
	private Screen parent;
	protected MultiplayerServerListWidget serverListWidget;
	private ServerList serverList;
	private ButtonWidget buttonEdit;
	private ButtonWidget buttonJoin;
	private ButtonWidget buttonDelete;
	private ServerInfo selectedEntry;
	private LanServerQueryManager.LanServerEntryList lanServers;
	private LanServerQueryManager.LanServerDetector lanServerDetector;
	public MultiplayerScreen(Screen parent) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	private void refresh() { throw new UnsupportedOperationException(); }
	private void removeEntry(boolean confirmed) { throw new UnsupportedOperationException(); }
	private void editEntry(boolean confirmed) { throw new UnsupportedOperationException(); }
	private void addEntry(boolean confirmed) { throw new UnsupportedOperationException(); }
	private void directConnect(boolean confirmed) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void connect(ServerInfo entry) { throw new UnsupportedOperationException(); }
	protected void updateButtonActivationStates() { throw new UnsupportedOperationException(); }
	public MultiplayerServerListPinger getServerListPinger() { throw new UnsupportedOperationException(); }
	public ServerList getServerList() { throw new UnsupportedOperationException(); }
	public MultiplayerScreen() {}
}
