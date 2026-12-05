package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.LecternScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerListener;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import java.util.Objects;

public class LecternScreen extends BookScreen implements ScreenHandlerProvider<LecternScreenHandler> {
	private static int BUTTON_WIDTH;
	private static int PAGE_PREV_BUTTON_ID;
	private static int PAGE_NEXT_BUTTON_ID;
	private static int TAKE_BOOK_BUTTON_ID;
	private static int PAGE_JUMP_OFFSET;
	private static Text TAKE_BOOK_TEXT;
	private LecternScreenHandler handler;
	private ScreenHandlerListener listener;
	public LecternScreen(LecternScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	public LecternScreenHandler getScreenHandler() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	protected void addCloseButton() { throw new UnsupportedOperationException(); }
	protected void goToPreviousPage() { throw new UnsupportedOperationException(); }
	protected void goToNextPage() { throw new UnsupportedOperationException(); }
	protected boolean jumpToPage(int page) { throw new UnsupportedOperationException(); }
	private void sendButtonPressPacket(int id) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	void updatePageProvider() { throw new UnsupportedOperationException(); }
	void updatePage() { throw new UnsupportedOperationException(); }
	protected void closeScreen() { throw new UnsupportedOperationException(); }
	public LecternScreen() {}
}
