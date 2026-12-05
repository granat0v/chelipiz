package net.minecraft.client.gui.hud.spectator;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.GameMode;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TeleportSpectatorMenu implements SpectatorMenuCommandGroup, SpectatorMenuCommand {
	private static Identifier TELEPORT_TO_PLAYER_TEXTURE;
	private static Comparator<PlayerListEntry> ORDERING;
	private static Text TELEPORT_TEXT;
	private static Text PROMPT_TEXT;
	private List<SpectatorMenuCommand> elements;
	public TeleportSpectatorMenu() { throw new UnsupportedOperationException(); }
	public TeleportSpectatorMenu(Collection<PlayerListEntry> entries) { throw new UnsupportedOperationException(); }
	public List<SpectatorMenuCommand> getCommands() { throw new UnsupportedOperationException(); }
	public Text getPrompt() { throw new UnsupportedOperationException(); }
	public void use(SpectatorMenu menu) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public void renderIcon(DrawContext context, float brightness, float alpha) { throw new UnsupportedOperationException(); }
	public boolean isEnabled() { throw new UnsupportedOperationException(); }
}
