package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.text.Text;

public class SleepingChatScreen extends ChatScreen {
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int BUTTON_Y_OFFSET;
	private ButtonWidget stopSleepingButton;
	public SleepingChatScreen(String string, boolean draft) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public boolean charTyped(CharInput input) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	private void stopSleeping() { throw new UnsupportedOperationException(); }
	public void closeChatIfEmpty() { throw new UnsupportedOperationException(); }
	public SleepingChatScreen() {}
}
