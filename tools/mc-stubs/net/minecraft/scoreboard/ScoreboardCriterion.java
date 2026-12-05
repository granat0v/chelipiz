package net.minecraft.scoreboard;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.registry.Registries;
import net.minecraft.stat.StatType;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class ScoreboardCriterion {
	private static Map<String, ScoreboardCriterion> SIMPLE_CRITERIA;
	private static Map<String, ScoreboardCriterion> CRITERIA;
	public static Codec<ScoreboardCriterion> CODEC;
	public static ScoreboardCriterion DUMMY;
	public static ScoreboardCriterion TRIGGER;
	public static ScoreboardCriterion DEATH_COUNT;
	public static ScoreboardCriterion PLAYER_KILL_COUNT;
	public static ScoreboardCriterion TOTAL_KILL_COUNT;
	public static ScoreboardCriterion HEALTH;
	public static ScoreboardCriterion FOOD;
	public static ScoreboardCriterion AIR;
	public static ScoreboardCriterion ARMOR;
	public static ScoreboardCriterion XP;
	public static ScoreboardCriterion LEVEL;
	public static ScoreboardCriterion[] TEAM_KILLS;
	public static ScoreboardCriterion[] KILLED_BY_TEAMS;
	private String name;
	private boolean readOnly;
	private RenderType defaultRenderType;
	public static ScoreboardCriterion create(String name, boolean readOnly, RenderType defaultRenderType) { throw new UnsupportedOperationException(); }
	public static ScoreboardCriterion create(String name) { throw new UnsupportedOperationException(); }
	public ScoreboardCriterion(String name) { throw new UnsupportedOperationException(); }
	public ScoreboardCriterion(String name, boolean readOnly, RenderType defaultRenderType) { throw new UnsupportedOperationException(); }
	public static Set<String> getAllSimpleCriteria() { throw new UnsupportedOperationException(); }
	public static Optional<ScoreboardCriterion> getOrCreateStatCriterion(String name) { throw new UnsupportedOperationException(); }
	private static <T>Optional<ScoreboardCriterion> getOrCreateStatCriterion(StatType<T> statType, Identifier id) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public boolean isReadOnly() { throw new UnsupportedOperationException(); }
	public RenderType getDefaultRenderType() { throw new UnsupportedOperationException(); }
	public enum RenderType implements StringIdentifiable {
		INTEGER, HEARTS;
		RenderType() {}
		public static StringIdentifiable.EnumCodec<RenderType> CODEC;
		private String name;
		RenderType(String name) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public static RenderType getType(String name) { throw new UnsupportedOperationException(); }
	}
	public ScoreboardCriterion() {}
}
