package net.minecraft.client.gui.hud;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.*;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class SubtitlesHud implements SoundInstanceListener {
	private static long REMOVE_DELAY_MS;
	private static float BACKGROUND_OPACITY;
	private static int SUBTITLE_BOTTOM_OFFSET;
	private static int LINE_HEIGHT;
	private static int ARROW_MARGIN;
	private static float FORWARD_THRESHOLD;
	private static int ALPHA_MAX;
	private static int ALPHA_MIN;
	private MinecraftClient client;
	private List<SubtitleEntry> entries;
	private List<SubtitleEntry> audibleEntries;
	private boolean enabled;
	public SubtitlesHud(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context) { throw new UnsupportedOperationException(); }
	public void onSoundPlayed(SoundInstance sound, WeightedSoundSet soundSet, float range) { throw new UnsupportedOperationException(); }
	record SoundEntry(Vec3d location, long time) {
	}
	static class SubtitleEntry {
		private Text text;
		private float range;
		private List<SoundEntry> sounds;
		public SubtitleEntry(Text text, float range, Vec3d pos) { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
		public SoundEntry getNearestSound(Vec3d pos) { throw new UnsupportedOperationException(); }
		public void reset(Vec3d pos) { throw new UnsupportedOperationException(); }
		public boolean canHearFrom(Vec3d pos) { throw new UnsupportedOperationException(); }
		public void removeExpired(double expiry) { throw new UnsupportedOperationException(); }
		public boolean hasSounds() { throw new UnsupportedOperationException(); }
		public SubtitleEntry() {}
	}
	public SubtitlesHud() {}
}
