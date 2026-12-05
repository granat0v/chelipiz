package net.minecraft.client.gui.hud.spectator;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.c2s.play.SpectatorTeleportC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;

public class TeleportToSpecificPlayerSpectatorCommand implements SpectatorMenuCommand {
	private PlayerListEntry player;
	private Text name;
	public TeleportToSpecificPlayerSpectatorCommand(PlayerListEntry player) { throw new UnsupportedOperationException(); }
	public void use(SpectatorMenu menu) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public void renderIcon(DrawContext context, float brightness, float alpha) { throw new UnsupportedOperationException(); }
	public boolean isEnabled() { throw new UnsupportedOperationException(); }
	public TeleportToSpecificPlayerSpectatorCommand() {}
}
