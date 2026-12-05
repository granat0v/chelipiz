package net.minecraft.client.realms.gui.screen.tab;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.tab.GridScreenTab;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.GridWidget;
import net.minecraft.client.gui.widget.Positioner;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.WorldTemplate;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.realms.gui.RealmsWorldSlotButton;
import net.minecraft.client.realms.gui.screen.*;
import net.minecraft.client.realms.task.SwitchMinigameTask;
import net.minecraft.client.realms.task.SwitchSlotTask;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class RealmsWorldsTab extends GridScreenTab implements RealmsUpdatableTab {
	public static Text TITLE_TEXT;
	private RealmsConfigureWorldScreen screen;
	private MinecraftClient client;
	private RealmsServer server;
	private ButtonWidget optionsButton;
	private ButtonWidget backupButton;
	private ButtonWidget resetButton;
	private List<RealmsWorldSlotButton> slotButtons;
	public RealmsWorldsTab(RealmsConfigureWorldScreen screen, MinecraftClient client, RealmsServer server) { throw new UnsupportedOperationException(); }
	private void reset() { throw new UnsupportedOperationException(); }
	private void switchMinigame(WorldTemplate template) { throw new UnsupportedOperationException(); }
	private boolean isMinigame() { throw new UnsupportedOperationException(); }
	public void onLoaded(RealmsServer server) { throw new UnsupportedOperationException(); }
	public void update(RealmsServer server) { throw new UnsupportedOperationException(); }
	private RealmsWorldSlotButton createSlotButton(int slotIndex) { throw new UnsupportedOperationException(); }
	private void showSwitchMinigameScreen() { throw new UnsupportedOperationException(); }
	private void switchWorld(int slotId, RealmsServer server) { throw new UnsupportedOperationException(); }
	private void createWorld(int slotId, RealmsServer server) { throw new UnsupportedOperationException(); }
	public RealmsWorldsTab() {}
}
