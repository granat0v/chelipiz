package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.Ordering;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.widget.TextWidget;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class StatusEffectsDisplay {
	private static Identifier BACKGROUND_TEXTURE;
	private static Identifier AMBIENT_BACKGROUND_TEXTURE;
	private static int EFFECT_ICON_SIZE;
	public static int EFFECT_ICON_OFFSET;
	private static int EFFECT_BACKGROUND_HEIGHT;
	public static int MIN_PANEL_WIDTH;
	private HandledScreen<?> parent;
	private MinecraftClient client;
	public StatusEffectsDisplay(HandledScreen<?> parent) { throw new UnsupportedOperationException(); }
	public boolean shouldHideStatusEffectHud() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void drawStatusEffects(DrawContext context, Collection<StatusEffectInstance> effects, int x, int spacing, int mouseX, int mouseY, int width) { throw new UnsupportedOperationException(); }
	private int drawStatusEffectBackgrounds(DrawContext context, TextRenderer textRenderer, Text description, Text duration, int x, int y, boolean ambient, int width) { throw new UnsupportedOperationException(); }
	private void drawTexts(DrawContext context, Text description, Text duration, TextRenderer textRenderer, int x, int y, int width, int height, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private Text getStatusEffectDescription(StatusEffectInstance statusEffect) { throw new UnsupportedOperationException(); }
	public StatusEffectsDisplay() {}
}
