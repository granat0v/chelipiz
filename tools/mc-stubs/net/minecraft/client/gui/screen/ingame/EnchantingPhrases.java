package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;

public class EnchantingPhrases {
	private static StyleSpriteSource FONT_ID;
	private static Style STYLE;
	private static EnchantingPhrases INSTANCE;
	private static int MIN_WORDS;
	private static int MAX_EXTRA_WORDS;
	private Random random;
	private String[] phrases;
	public EnchantingPhrases() { throw new UnsupportedOperationException(); }
	public static EnchantingPhrases getInstance() { throw new UnsupportedOperationException(); }
	public StringVisitable generatePhrase(TextRenderer textRenderer, int width) { throw new UnsupportedOperationException(); }
	public void setSeed(long seed) { throw new UnsupportedOperationException(); }
}
