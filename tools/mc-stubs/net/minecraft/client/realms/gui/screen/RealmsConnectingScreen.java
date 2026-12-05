package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.ServiceQuality;
import net.minecraft.client.realms.dto.RealmsServerAddress;
import net.minecraft.client.realms.task.LongRunningTask;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class RealmsConnectingScreen extends RealmsLongRunningMcoTaskScreen {
	private LongRunningTask connectTask;
	private RealmsServerAddress serverAddress;
	private DirectionalLayoutWidget footerLayout;
	public RealmsConnectingScreen(Screen parent, RealmsServerAddress serverAddress, LongRunningTask connectTask) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void onCancel() { throw new UnsupportedOperationException(); }
	public RealmsConnectingScreen() {}
}
