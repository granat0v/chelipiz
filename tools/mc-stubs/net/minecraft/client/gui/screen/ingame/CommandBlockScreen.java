package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.CommandBlockBlockEntity;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.network.packet.c2s.play.UpdateCommandBlockC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.world.CommandBlockExecutor;

public class CommandBlockScreen extends AbstractCommandBlockScreen {
	private static int TRACK_OUTPUT_BUTTON_HEIGHT;
	private static int MODE_BUTTON_WIDTH;
	private static int MODE_BUTTON_HEIGHT;
	private static int MODE_BUTTON_Y;
	private static int MODE_BUTTON_SPACING;
	private CommandBlockBlockEntity blockEntity;
	private CyclingButtonWidget<CommandBlockBlockEntity.Type> modeButton;
	private CyclingButtonWidget<Boolean> conditionalModeButton;
	private CyclingButtonWidget<Boolean> redstoneTriggerButton;
	private CommandBlockBlockEntity.Type mode;
	private boolean conditional;
	private boolean autoActivate;
	public CommandBlockScreen(CommandBlockBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	CommandBlockExecutor getCommandExecutor() { throw new UnsupportedOperationException(); }
	int getTrackOutputButtonHeight() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void addAdditionalButtons() { throw new UnsupportedOperationException(); }
	private void setButtonsActive(boolean active) { throw new UnsupportedOperationException(); }
	public void updateCommandBlock() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	protected void syncSettingsToServer() { throw new UnsupportedOperationException(); }
	public CommandBlockScreen() {}
}
