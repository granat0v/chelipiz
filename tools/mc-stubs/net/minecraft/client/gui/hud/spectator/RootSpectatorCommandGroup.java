package net.minecraft.client.gui.hud.spectator;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import java.util.List;

public class RootSpectatorCommandGroup implements SpectatorMenuCommandGroup {
	private static Text PROMPT_TEXT;
	private List<SpectatorMenuCommand> elements;
	public RootSpectatorCommandGroup() { throw new UnsupportedOperationException(); }
	public List<SpectatorMenuCommand> getCommands() { throw new UnsupportedOperationException(); }
	public Text getPrompt() { throw new UnsupportedOperationException(); }
}
