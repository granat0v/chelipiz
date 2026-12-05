package net.minecraft.scoreboard;

import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public record ScoreboardEntry(String owner, int value, Text display, NumberFormat numberFormatOverride) {
	public boolean hidden() { throw new UnsupportedOperationException(); }
	public Text name() { throw new UnsupportedOperationException(); }
	public MutableText formatted(NumberFormat format) { throw new UnsupportedOperationException(); }
}
