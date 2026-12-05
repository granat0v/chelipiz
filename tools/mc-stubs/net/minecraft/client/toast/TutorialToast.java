package net.minecraft.client.toast;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class TutorialToast implements Toast {
	private static Identifier TEXTURE;
	public static int PROGRESS_BAR_WIDTH;
	public static int PROGRESS_BAR_HEIGHT;
	public static int PROGRESS_BAR_X;
	public static int PADDING;
	private static int ICON_PADDING;
	private static int TEXT_PADDING;
	private static int TITLE_PADDING;
	private static int ICON_WIDTH;
	private static int TEXT_WIDTH;
	private static float LERP_SPEED;
	private Type type;
	private List<OrderedText> text;
	private Toast.Visibility visibility;
	private long lastTime;
	private float lastProgress;
	private float progress;
	private boolean hasProgressBar;
	private int displayDuration;
	public TutorialToast(TextRenderer textRenderer, Type type, Text title, Text description, boolean hasProgressBar, int displayDuration) { throw new UnsupportedOperationException(); }
	public TutorialToast(TextRenderer textRenderer, Type type, Text title, Text description, boolean hasProgressBar) { throw new UnsupportedOperationException(); }
	public Toast.Visibility getVisibility() { throw new UnsupportedOperationException(); }
	public void update(ToastManager manager, long time) { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	private int getTextHeight() { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, TextRenderer textRenderer, long startTime) { throw new UnsupportedOperationException(); }
	public void hide() { throw new UnsupportedOperationException(); }
	public void setProgress(float progress) { throw new UnsupportedOperationException(); }
	public enum Type {
		MOVEMENT_KEYS, MOUSE, TREE, RECIPE_BOOK, WOODEN_PLANKS, SOCIAL_INTERACTIONS, RIGHT_CLICK;
		Type() {}
		private Identifier texture;
		Type(Identifier texture) { throw new UnsupportedOperationException(); }
		public void drawIcon(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	}
	public TutorialToast() {}
}
