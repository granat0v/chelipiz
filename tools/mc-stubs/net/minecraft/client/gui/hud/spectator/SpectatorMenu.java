package net.minecraft.client.gui.hud.spectator;

import com.google.common.base.MoreObjects;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import java.util.List;

public class SpectatorMenu {
	static Identifier CLOSE_TEXTURE;
	static Identifier SCROLL_LEFT_TEXTURE;
	static Identifier SCROLL_RIGHT_TEXTURE;
	private static SpectatorMenuCommand CLOSE_COMMAND;
	private static SpectatorMenuCommand PREVIOUS_PAGE_COMMAND;
	private static SpectatorMenuCommand NEXT_PAGE_COMMAND;
	private static SpectatorMenuCommand DISABLED_NEXT_PAGE_COMMAND;
	private static int CLOSE_SLOT;
	private static int NEXT_PAGE_SLOT;
	private static int COMMANDS_PER_PAGE;
	static Text CLOSE_TEXT;
	static Text PREVIOUS_PAGE_TEXT;
	static Text NEXT_PAGE_TEXT;
	public static SpectatorMenuCommand BLANK_COMMAND;
	private SpectatorMenuCloseCallback closeCallback;
	private SpectatorMenuCommandGroup currentGroup;
	private int selectedSlot;
	public int page;
	public SpectatorMenu(SpectatorMenuCloseCallback closeCallback) { throw new UnsupportedOperationException(); }
	public SpectatorMenuCommand getCommand(int slot) { throw new UnsupportedOperationException(); }
	public List<SpectatorMenuCommand> getCommands() { throw new UnsupportedOperationException(); }
	public SpectatorMenuCommand getSelectedCommand() { throw new UnsupportedOperationException(); }
	public SpectatorMenuCommandGroup getCurrentGroup() { throw new UnsupportedOperationException(); }
	public void useCommand(int slot) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public int getSelectedSlot() { throw new UnsupportedOperationException(); }
	public void selectElement(SpectatorMenuCommandGroup group) { throw new UnsupportedOperationException(); }
	public SpectatorMenuState getCurrentState() { throw new UnsupportedOperationException(); }
	static class ChangePageSpectatorMenuCommand implements SpectatorMenuCommand {
		private int direction;
		private boolean enabled;
		public ChangePageSpectatorMenuCommand(int direction, boolean enabled) { throw new UnsupportedOperationException(); }
		public void use(SpectatorMenu menu) { throw new UnsupportedOperationException(); }
		public Text getName() { throw new UnsupportedOperationException(); }
		public void renderIcon(DrawContext context, float brightness, float alpha) { throw new UnsupportedOperationException(); }
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
		public ChangePageSpectatorMenuCommand() {}
	}
	static class CloseSpectatorMenuCommand implements SpectatorMenuCommand {
		public void use(SpectatorMenu menu) { throw new UnsupportedOperationException(); }
		public Text getName() { throw new UnsupportedOperationException(); }
		public void renderIcon(DrawContext context, float brightness, float alpha) { throw new UnsupportedOperationException(); }
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
	}
	public SpectatorMenu() {}
}
