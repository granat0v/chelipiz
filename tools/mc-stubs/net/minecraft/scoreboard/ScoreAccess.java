package net.minecraft.scoreboard;

import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public interface ScoreAccess {
	int getScore();
	void setScore(int score);
	default int incrementScore(int amount) { throw new UnsupportedOperationException(); }
	default int incrementScore() { throw new UnsupportedOperationException(); }
	default void resetScore() { throw new UnsupportedOperationException(); }
	boolean isLocked();
	void unlock();
	void lock();
	Text getDisplayText();
	void setDisplayText(Text text);
	void setNumberFormat(NumberFormat numberFormat);
}
