package net.minecraft.client.gui.screen;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.LogoDrawer;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.render.block.entity.AbstractEndPortalBlockEntityRenderer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.sound.MusicSound;
import net.minecraft.sound.MusicType;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.math.random.Random;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.List;

public class CreditsScreen extends Screen {
	private static Identifier VIGNETTE_TEXTURE;
	private static Logger LOGGER;
	private static Text SEPARATOR_LINE;
	private static String CENTERED_LINE_PREFIX;
	private static String OBFUSCATION_PLACEHOLDER;
	private static float SPACE_BAR_SPEED_MULTIPLIER;
	private static float CTRL_KEY_SPEED_MULTIPLIER;
	private static int KEY_LEFT_CTRL;
	private static int KEY_RIGHT_CTRL;
	private static int KEY_SPACE;
	private static int CREDITS_LINE_HEIGHT;
	private static int CREDITS_WRAP_WIDTH;
	private static int LOGO_OFFSET_Y;
	private static int CREDITS_BOTTOM_PADDING;
	private static Identifier END_POEM_TEXT_LOCATION;
	private static Identifier CREDITS_TEXT_LOCATION;
	private static Identifier POST_CREDITS_TEXT_LOCATION;
	private boolean endCredits;
	private Runnable finishAction;
	private float time;
	private List<OrderedText> credits;
	private List<Text> narratedCredits;
	private IntSet centeredLines;
	private int creditsHeight;
	private boolean spaceKeyPressed;
	private IntSet pressedCtrlKeys;
	private float speed;
	private float baseSpeed;
	private int speedMultiplier;
	private LogoDrawer logoDrawer;
	public CreditsScreen(boolean endCredits, Runnable finishAction) { throw new UnsupportedOperationException(); }
	private float getSpeed() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean keyReleased(KeyInput input) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void closeScreen() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	private void load(Identifier fileLocation, CreditsReader reader) { throw new UnsupportedOperationException(); }
	private void readPoem(Reader reader) throws IOException { throw new UnsupportedOperationException(); }
	private void readCredits(Reader reader) { throw new UnsupportedOperationException(); }
	private void addEmptyLine() { throw new UnsupportedOperationException(); }
	private void addText(String text) { throw new UnsupportedOperationException(); }
	private void addText(Text text, boolean centered, boolean narrate) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void renderVignette(DrawContext context) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderDarkening(DrawContext context, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean keepOpenThroughPortal() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public MusicSound getMusic() { throw new UnsupportedOperationException(); }
	interface CreditsReader {
		void read(Reader reader) throws IOException;
	}
	public CreditsScreen() {}
}
