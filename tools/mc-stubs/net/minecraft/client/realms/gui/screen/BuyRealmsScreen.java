package net.minecraft.client.realms.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ScrollableTextWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.resource.ResourceManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Urls;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;

public class BuyRealmsScreen extends RealmsScreen {
	private static Text POPUP_TEXT;
	private static Text CLOSE_TEXT;
	private static Identifier POPUP_BACKGROUND_TEXTURE;
	private static Identifier TRIAL_AVAILABLE_TEXTURE;
	private static ButtonTextures CROSS_BUTTON_TEXTURES;
	private static int IMAGE_WIDTH;
	private static int IMAGE_HEIGHT;
	private static int LOGO_PADDING;
	private static int CONTENT_PADDING;
	private static int BUTTON_MARGIN;
	private static int POPUP_WIDTH;
	private static int POPUP_HEIGHT;
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int IMAGE_DISPLAY_TICKS;
	private static List<Identifier> realmsImages;
	private Screen parent;
	private boolean trialAvailable;
	private ButtonWidget trialButton;
	private int realmsImageIndex;
	private int realmsImageDisplayTime;
	public BuyRealmsScreen(Screen parent, boolean trialAvailable) { throw new UnsupportedOperationException(); }
	public static void refreshImages(ResourceManager resourceManager) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public static void drawTrialAvailableTexture(DrawContext context, ButtonWidget button) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private int getLeft() { throw new UnsupportedOperationException(); }
	private int getTop() { throw new UnsupportedOperationException(); }
	private int getRight() { throw new UnsupportedOperationException(); }
	private int getBottom() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public BuyRealmsScreen() {}
}
