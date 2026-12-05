package net.minecraft.scoreboard;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.NumberFormatTypes;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class ScoreboardScore implements ReadableScoreboardScore {
	private int score;
	private boolean locked;
	private Text displayText;
	private NumberFormat numberFormat;
	public ScoreboardScore() { throw new UnsupportedOperationException(); }
	public ScoreboardScore(Packed packed) { throw new UnsupportedOperationException(); }
	public Packed toPacked() { throw new UnsupportedOperationException(); }
	public int getScore() { throw new UnsupportedOperationException(); }
	public void setScore(int score) { throw new UnsupportedOperationException(); }
	public boolean isLocked() { throw new UnsupportedOperationException(); }
	public void setLocked(boolean locked) { throw new UnsupportedOperationException(); }
	public Text getDisplayText() { throw new UnsupportedOperationException(); }
	public void setDisplayText(Text displayText) { throw new UnsupportedOperationException(); }
	public NumberFormat getNumberFormat() { throw new UnsupportedOperationException(); }
	public void setNumberFormat(NumberFormat numberFormat) { throw new UnsupportedOperationException(); }
	public record Packed(int value, boolean locked, Optional<Text> display, Optional<NumberFormat> numberFormat) {
		public static MapCodec<Packed> CODEC;
	}
}
