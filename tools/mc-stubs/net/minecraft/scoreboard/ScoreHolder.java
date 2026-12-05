package net.minecraft.scoreboard;

import com.mojang.authlib.GameProfile;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public interface ScoreHolder {
	public static final String WILDCARD_NAME = null;
	public static final ScoreHolder WILDCARD = null;
	String getNameForScoreboard();
	default Text getDisplayName() { throw new UnsupportedOperationException(); }
	default Text getStyledDisplayName() { throw new UnsupportedOperationException(); }
	static ScoreHolder fromName(String name) { throw new UnsupportedOperationException(); }
	static ScoreHolder fromProfile(GameProfile gameProfile) { throw new UnsupportedOperationException(); }
}
