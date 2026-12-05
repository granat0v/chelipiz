package net.minecraft.scoreboard;

import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.text.MutableText;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public interface ReadableScoreboardScore {
	int getScore();
	boolean isLocked();
	NumberFormat getNumberFormat();
	default MutableText getFormattedScore(NumberFormat fallbackFormat) { throw new UnsupportedOperationException(); }
	static MutableText getFormattedScore(ReadableScoreboardScore score, NumberFormat fallbackFormat) { throw new UnsupportedOperationException(); }
}
