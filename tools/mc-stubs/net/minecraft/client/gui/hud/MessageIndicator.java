package net.minecraft.client.gui.hud;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public record MessageIndicator(int indicatorColor, MessageIndicator.Icon icon, Text text, String loggedName) {
	private static Text SYSTEM_TEXT;
	private static Text SINGLE_PLAYER_TEXT;
	private static Text NOT_SECURE_TEXT;
	private static Text MODIFIED_TEXT;
	private static Text ERROR_TEXT;
	private static int NOT_SECURE_COLOR;
	private static int MODIFIED_COLOR;
	private static int CHAT_ERROR_COLOR;
	private static MessageIndicator SYSTEM;
	private static MessageIndicator SINGLE_PLAYER;
	private static MessageIndicator NOT_SECURE;
	private static MessageIndicator CHAT_ERROR;
	public static MessageIndicator system() { throw new UnsupportedOperationException(); }
	public static MessageIndicator singlePlayer() { throw new UnsupportedOperationException(); }
	public static MessageIndicator notSecure() { throw new UnsupportedOperationException(); }
	public static MessageIndicator modified(String originalText) { throw new UnsupportedOperationException(); }
	public static MessageIndicator chatError() { throw new UnsupportedOperationException(); }
	public enum Icon {
		CHAT_MODIFIED;
		Icon() {}
		public Identifier texture;
		public int width;
		public int height;
		Icon(Identifier texture, int width, int height) { throw new UnsupportedOperationException(); }
		public void draw(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	}
}
