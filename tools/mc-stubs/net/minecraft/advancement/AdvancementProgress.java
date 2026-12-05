package net.minecraft.advancement;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.criterion.CriterionProgress;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class AdvancementProgress implements Comparable<AdvancementProgress> {
	private static int MIN_PROGRESS_BAR_REQUIREMENTS;
	private static DateTimeFormatter TIME_FORMATTER;
	private static Codec<Instant> TIME_CODEC;
	private static Codec<Map<String, CriterionProgress>> MAP_CODEC;
	public static Codec<AdvancementProgress> CODEC;
	private Map<String, CriterionProgress> criteriaProgresses;
	private AdvancementRequirements requirements;
	public AdvancementProgress(Map<String, CriterionProgress> criteriaProgresses) { throw new UnsupportedOperationException(); }
	public AdvancementProgress() { throw new UnsupportedOperationException(); }
	public void init(AdvancementRequirements requirements) { throw new UnsupportedOperationException(); }
	public boolean isDone() { throw new UnsupportedOperationException(); }
	public boolean isAnyObtained() { throw new UnsupportedOperationException(); }
	public boolean obtain(String name) { throw new UnsupportedOperationException(); }
	public boolean reset(String name) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void toPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static AdvancementProgress fromPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public CriterionProgress getCriterionProgress(String name) { throw new UnsupportedOperationException(); }
	private boolean isCriterionObtained(String name) { throw new UnsupportedOperationException(); }
	public float getProgressBarPercentage() { throw new UnsupportedOperationException(); }
	public Text getProgressBarFraction() { throw new UnsupportedOperationException(); }
	private int countObtainedRequirements() { throw new UnsupportedOperationException(); }
	public Iterable<String> getUnobtainedCriteria() { throw new UnsupportedOperationException(); }
	public Iterable<String> getObtainedCriteria() { throw new UnsupportedOperationException(); }
	public Instant getEarliestProgressObtainDate() { throw new UnsupportedOperationException(); }
	public int compareTo(AdvancementProgress other) { throw new UnsupportedOperationException(); }
}
