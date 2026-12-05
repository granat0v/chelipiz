package net.minecraft.client.gui.screen.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class BackupPromptScreen extends Screen {
	private static int TITLE_Y;
	private static int TEXT_Y;
	private static int LINE_HEIGHT;
	private static int BUTTON_OFFSET_X;
	private static int BUTTON_OFFSET_X_CENTER;
	private static int BUTTON_OFFSET_X_RIGHT;
	private static Text SKIP_BUTTON_TEXT;
	public static Text CONFIRM_BUTTON_TEXT;
	private Runnable onCancel;
	protected BackupPromptScreen.Callback callback;
	private Text subtitle;
	private boolean showEraseCacheCheckbox;
	private MultilineText wrappedText;
	public Text firstButtonText;
	protected int contentY;
	private CheckboxWidget eraseCacheCheckbox;
	public BackupPromptScreen(Runnable onCancel, BackupPromptScreen.Callback callback, Text title, Text subtitle, boolean showEraseCacheCheckbox) { throw new UnsupportedOperationException(); }
	public BackupPromptScreen(Runnable onCancel, BackupPromptScreen.Callback callback, Text title, Text subtitle, Text firstButtonText, boolean showEraseCacheCheckbox) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public interface Callback {
		void proceed(boolean backup, boolean eraseCache);
	}
	public BackupPromptScreen() {}
}
