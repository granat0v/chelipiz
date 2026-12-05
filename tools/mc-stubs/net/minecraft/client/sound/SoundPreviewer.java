package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.jspecify.annotations.Nullable;

public final class SoundPreviewer {
	private static SoundInstance currentSoundPreview;
	private static SoundCategory category;
	public static void preview(SoundManager manager, SoundCategory category, float volume) { throw new UnsupportedOperationException(); }
	private static void stopPreviewOfOtherCategory(SoundManager manager, SoundCategory category) { throw new UnsupportedOperationException(); }
	private static boolean canPlaySound(SoundManager manager) { throw new UnsupportedOperationException(); }
}
