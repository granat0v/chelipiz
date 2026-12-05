package net.minecraft.scoreboard;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.NumberFormatTypes;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Optional;

public class ScoreboardObjective {
	private Scoreboard scoreboard;
	private String name;
	private ScoreboardCriterion criterion;
	private Text displayName;
	private Text bracketedDisplayName;
	private ScoreboardCriterion.RenderType renderType;
	private boolean displayAutoUpdate;
	private NumberFormat numberFormat;
	public ScoreboardObjective(Scoreboard scoreboard, String name, ScoreboardCriterion criterion, Text displayName, ScoreboardCriterion.RenderType renderType, boolean displayAutoUpdate, NumberFormat numberFormat) { throw new UnsupportedOperationException(); }
	public Packed pack() { throw new UnsupportedOperationException(); }
	public Scoreboard getScoreboard() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public ScoreboardCriterion getCriterion() { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public boolean shouldDisplayAutoUpdate() { throw new UnsupportedOperationException(); }
	public NumberFormat getNumberFormat() { throw new UnsupportedOperationException(); }
	public NumberFormat getNumberFormatOr(NumberFormat fallback) { throw new UnsupportedOperationException(); }
	private Text generateBracketedDisplayName() { throw new UnsupportedOperationException(); }
	public Text toHoverableText() { throw new UnsupportedOperationException(); }
	public void setDisplayName(Text displayName) { throw new UnsupportedOperationException(); }
	public ScoreboardCriterion.RenderType getRenderType() { throw new UnsupportedOperationException(); }
	public void setRenderType(ScoreboardCriterion.RenderType renderType) { throw new UnsupportedOperationException(); }
	public void setDisplayAutoUpdate(boolean displayAutoUpdate) { throw new UnsupportedOperationException(); }
	public void setNumberFormat(NumberFormat numberFormat) { throw new UnsupportedOperationException(); }
	public record Packed(String name, ScoreboardCriterion criteria, Text displayName, ScoreboardCriterion.RenderType renderType, boolean displayAutoUpdate, Optional<NumberFormat> numberFormat) {
		public static Codec<Packed> CODEC;
	}
	public ScoreboardObjective() {}
}
