package net.minecraft.client.gui.hud.spectator;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.GameMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class TeamTeleportSpectatorMenu implements SpectatorMenuCommandGroup, SpectatorMenuCommand {
	private static Identifier TEXTURE;
	private static Text TEAM_TELEPORT_TEXT;
	private static Text PROMPT_TEXT;
	private List<SpectatorMenuCommand> commands;
	public TeamTeleportSpectatorMenu() { throw new UnsupportedOperationException(); }
	private static List<SpectatorMenuCommand> buildCommands(MinecraftClient client, Scoreboard scoreboard) { throw new UnsupportedOperationException(); }
	public List<SpectatorMenuCommand> getCommands() { throw new UnsupportedOperationException(); }
	public Text getPrompt() { throw new UnsupportedOperationException(); }
	public void use(SpectatorMenu menu) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public void renderIcon(DrawContext context, float brightness, float alpha) { throw new UnsupportedOperationException(); }
	public boolean isEnabled() { throw new UnsupportedOperationException(); }
	static class TeleportToSpecificTeamCommand implements SpectatorMenuCommand {
		private static int ICON_PADDING;
		private static int ICON_INNER_SIZE;
		private static int SKIN_OFFSET;
		private static int SKIN_SIZE;
		private static int COLOR_CHANNEL_MAX;
		private Team team;
		private Supplier<SkinTextures> skinTexturesSupplier;
		private List<PlayerListEntry> scoreboardEntries;
		public TeleportToSpecificTeamCommand(Team team, List<PlayerListEntry> scoreboardEntries, Supplier<SkinTextures> skinTexturesSupplier) { throw new UnsupportedOperationException(); }
		public static Optional<SpectatorMenuCommand> create(MinecraftClient client, Team team) { throw new UnsupportedOperationException(); }
		public void use(SpectatorMenu menu) { throw new UnsupportedOperationException(); }
		public Text getName() { throw new UnsupportedOperationException(); }
		public void renderIcon(DrawContext context, float brightness, float alpha) { throw new UnsupportedOperationException(); }
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
		public TeleportToSpecificTeamCommand() {}
	}
}
