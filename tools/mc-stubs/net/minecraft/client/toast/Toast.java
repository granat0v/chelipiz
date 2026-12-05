package net.minecraft.client.toast;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public interface Toast {
	public static final Object TYPE = null;
	public static final int BASE_WIDTH = 0;
	public static final int BASE_HEIGHT = 0;
	Toast.Visibility getVisibility();
	void update(ToastManager manager, long time);
	default SoundEvent getSoundEvent() { throw new UnsupportedOperationException(); }
	void draw(DrawContext context, TextRenderer textRenderer, long startTime);
	default Object getType() { throw new UnsupportedOperationException(); }
	default float getXPos(int scaledWindowWidth, float visibleWidthPortion) { throw new UnsupportedOperationException(); }
	default float getYPos(int topIndex) { throw new UnsupportedOperationException(); }
	default int getWidth() { throw new UnsupportedOperationException(); }
	default int getHeight() { throw new UnsupportedOperationException(); }
	default int getRequiredSpaceCount() { throw new UnsupportedOperationException(); }
	default void onFinishedRendering() { throw new UnsupportedOperationException(); }
	enum Visibility {
		SHOW, HIDE;
		Visibility() {}
		private SoundEvent sound;
		Visibility(SoundEvent sound) { throw new UnsupportedOperationException(); }
		public void playSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	}
}
