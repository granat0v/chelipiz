package net.minecraft.client.gui.hud.spectator;

import com.google.common.base.MoreObjects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.List;

public class SpectatorMenuState {
	public static int NO_SELECTION;
	private List<SpectatorMenuCommand> commands;
	private int selectedSlot;
	public SpectatorMenuState(List<SpectatorMenuCommand> commands, int selectedSlot) { throw new UnsupportedOperationException(); }
	public SpectatorMenuCommand getCommand(int slot) { throw new UnsupportedOperationException(); }
	public int getSelectedSlot() { throw new UnsupportedOperationException(); }
	public SpectatorMenuState() {}
}
