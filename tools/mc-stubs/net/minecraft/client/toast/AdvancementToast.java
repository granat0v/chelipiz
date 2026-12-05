package net.minecraft.client.toast;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementDisplay;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.OrderedText;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class AdvancementToast implements Toast {
	private static Identifier TEXTURE;
	public static int DEFAULT_DURATION_MS;
	private AdvancementEntry advancement;
	private Toast.Visibility visibility;
	public AdvancementToast(AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
	public Toast.Visibility getVisibility() { throw new UnsupportedOperationException(); }
	public void update(ToastManager manager, long time) { throw new UnsupportedOperationException(); }
	public SoundEvent getSoundEvent() { throw new UnsupportedOperationException(); }
	private boolean isChallenge() { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, TextRenderer textRenderer, long startTime) { throw new UnsupportedOperationException(); }
	public AdvancementToast() {}
}
