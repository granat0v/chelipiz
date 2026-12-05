package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.vehicle.CommandBlockMinecartEntity;
import net.minecraft.network.packet.c2s.play.UpdateCommandBlockMinecartC2SPacket;
import net.minecraft.world.CommandBlockExecutor;

public class MinecartCommandBlockScreen extends AbstractCommandBlockScreen {
	private static int TRACK_OUTPUT_BUTTON_HEIGHT;
	private CommandBlockMinecartEntity commandBlockMinecart;
	public MinecartCommandBlockScreen(CommandBlockMinecartEntity commandBlockMinecartEntity) { throw new UnsupportedOperationException(); }
	public CommandBlockExecutor getCommandExecutor() { throw new UnsupportedOperationException(); }
	int getTrackOutputButtonHeight() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void syncSettingsToServer() { throw new UnsupportedOperationException(); }
	public MinecartCommandBlockScreen() {}
}
