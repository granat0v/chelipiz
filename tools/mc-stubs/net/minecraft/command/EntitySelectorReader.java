package net.minecraft.command;

import com.google.common.primitives.Doubles;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.command.v2.FabricEntitySelectorReader;
import net.minecraft.command.permission.PermissionSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.predicate.NumberRange;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.function.Object2FloatFunction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.*;

public class EntitySelectorReader implements FabricEntitySelectorReader {
	public static char SELECTOR_PREFIX;
	private static char ARGUMENTS_OPENING;
	private static char ARGUMENTS_CLOSING;
	public static char ARGUMENT_DEFINER;
	private static char ARGUMENT_SEPARATOR;
	public static char INVERT_MODIFIER;
	public static char TAG_MODIFIER;
	private static char NEAREST_PLAYER;
	private static char ALL_PLAYERS;
	private static char RANDOM_PLAYER;
	private static char SELF;
	private static char ALL_ENTITIES;
	private static char NEAREST_ENTITY;
	public static SimpleCommandExceptionType INVALID_ENTITY_EXCEPTION;
	public static DynamicCommandExceptionType UNKNOWN_SELECTOR_EXCEPTION;
	public static SimpleCommandExceptionType NOT_ALLOWED_EXCEPTION;
	public static SimpleCommandExceptionType MISSING_EXCEPTION;
	public static SimpleCommandExceptionType UNTERMINATED_EXCEPTION;
	public static DynamicCommandExceptionType VALUELESS_EXCEPTION;
	public static BiConsumer<Vec3d, List<? extends Entity>> NEAREST;
	public static BiConsumer<Vec3d, List<? extends Entity>> FURTHEST;
	public static BiConsumer<Vec3d, List<? extends Entity>> RANDOM;
	public static BiFunction<SuggestionsBuilder, Consumer<SuggestionsBuilder>, CompletableFuture<Suggestions>> DEFAULT_SUGGESTION_PROVIDER;
	private StringReader reader;
	private boolean atAllowed;
	private int limit;
	private boolean includesNonPlayers;
	private boolean localWorldOnly;
	private NumberRange.DoubleRange distance;
	private NumberRange.IntRange levelRange;
	private Double x;
	private Double y;
	private Double z;
	private Double dx;
	private Double dy;
	private Double dz;
	private NumberRange.AngleRange pitchRange;
	private NumberRange.AngleRange yawRange;
	private List<Predicate<Entity>> predicates;
	private BiConsumer<Vec3d, List<? extends Entity>> sorter;
	private boolean senderOnly;
	private String playerName;
	private int startCursor;
	private UUID uuid;
	private BiFunction<SuggestionsBuilder, Consumer<SuggestionsBuilder>, CompletableFuture<Suggestions>> suggestionProvider;
	private boolean selectsName;
	private boolean excludesName;
	private boolean hasLimit;
	private boolean hasSorter;
	private boolean selectsGameMode;
	private boolean excludesGameMode;
	private boolean selectsTeam;
	private boolean excludesTeam;
	private EntityType<?> entityType;
	private boolean excludesEntityType;
	private boolean selectsScores;
	private boolean selectsAdvancements;
	private boolean usesAt;
	public EntitySelectorReader(StringReader reader, boolean atAllowed) { throw new UnsupportedOperationException(); }
	public static <S>boolean shouldAllowAtSelectors(S source) { throw new UnsupportedOperationException(); }
	public static boolean canUseSelectors(PermissionSource source) { throw new UnsupportedOperationException(); }
	public EntitySelector build() { throw new UnsupportedOperationException(); }
	private Box createBox(double x, double y, double z) { throw new UnsupportedOperationException(); }
	private void buildPredicate() { throw new UnsupportedOperationException(); }
	private Predicate<Entity> rotationPredicate(NumberRange.AngleRange range, Object2FloatFunction<Entity> rotationGetter) { throw new UnsupportedOperationException(); }
	protected void readAtVariable() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	protected void readRegular() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	protected void readArguments() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public boolean readNegationCharacter() { throw new UnsupportedOperationException(); }
	public boolean readTagCharacter() { throw new UnsupportedOperationException(); }
	public StringReader getReader() { throw new UnsupportedOperationException(); }
	public void addPredicate(Predicate<Entity> predicate) { throw new UnsupportedOperationException(); }
	public void setLocalWorldOnly() { throw new UnsupportedOperationException(); }
	public NumberRange.DoubleRange getDistance() { throw new UnsupportedOperationException(); }
	public void setDistance(NumberRange.DoubleRange distance) { throw new UnsupportedOperationException(); }
	public NumberRange.IntRange getLevelRange() { throw new UnsupportedOperationException(); }
	public void setLevelRange(NumberRange.IntRange levelRange) { throw new UnsupportedOperationException(); }
	public NumberRange.AngleRange getPitchRange() { throw new UnsupportedOperationException(); }
	public void setPitchRange(NumberRange.AngleRange pitchRange) { throw new UnsupportedOperationException(); }
	public NumberRange.AngleRange getYawRange() { throw new UnsupportedOperationException(); }
	public void setYawRange(NumberRange.AngleRange yawRange) { throw new UnsupportedOperationException(); }
	public Double getX() { throw new UnsupportedOperationException(); }
	public Double getY() { throw new UnsupportedOperationException(); }
	public Double getZ() { throw new UnsupportedOperationException(); }
	public void setX(double x) { throw new UnsupportedOperationException(); }
	public void setY(double y) { throw new UnsupportedOperationException(); }
	public void setZ(double z) { throw new UnsupportedOperationException(); }
	public void setDx(double dx) { throw new UnsupportedOperationException(); }
	public void setDy(double dy) { throw new UnsupportedOperationException(); }
	public void setDz(double dz) { throw new UnsupportedOperationException(); }
	public Double getDx() { throw new UnsupportedOperationException(); }
	public Double getDy() { throw new UnsupportedOperationException(); }
	public Double getDz() { throw new UnsupportedOperationException(); }
	public void setLimit(int limit) { throw new UnsupportedOperationException(); }
	public void setIncludesNonPlayers(boolean includesNonPlayers) { throw new UnsupportedOperationException(); }
	public BiConsumer<Vec3d, List<? extends Entity>> getSorter() { throw new UnsupportedOperationException(); }
	public void setSorter(BiConsumer<Vec3d, List<? extends Entity>> sorter) { throw new UnsupportedOperationException(); }
	public EntitySelector read() throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static void suggestSelector(SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestSelector(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestNormal(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestSelectorRest(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestOpen(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestOptionOrEnd(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestOption(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestEndNext(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<Suggestions> suggestDefinerNext(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	public boolean isSenderOnly() { throw new UnsupportedOperationException(); }
	public void setSuggestionProvider(BiFunction<SuggestionsBuilder, Consumer<SuggestionsBuilder>, CompletableFuture<Suggestions>> suggestionProvider) { throw new UnsupportedOperationException(); }
	public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) { throw new UnsupportedOperationException(); }
	public boolean selectsName() { throw new UnsupportedOperationException(); }
	public void setSelectsName(boolean selectsName) { throw new UnsupportedOperationException(); }
	public boolean excludesName() { throw new UnsupportedOperationException(); }
	public void setExcludesName(boolean excludesName) { throw new UnsupportedOperationException(); }
	public boolean hasLimit() { throw new UnsupportedOperationException(); }
	public void setHasLimit(boolean hasLimit) { throw new UnsupportedOperationException(); }
	public boolean hasSorter() { throw new UnsupportedOperationException(); }
	public void setHasSorter(boolean hasSorter) { throw new UnsupportedOperationException(); }
	public boolean selectsGameMode() { throw new UnsupportedOperationException(); }
	public void setSelectsGameMode(boolean selectsGameMode) { throw new UnsupportedOperationException(); }
	public boolean excludesGameMode() { throw new UnsupportedOperationException(); }
	public void setExcludesGameMode(boolean excludesGameMode) { throw new UnsupportedOperationException(); }
	public boolean selectsTeam() { throw new UnsupportedOperationException(); }
	public void setSelectsTeam(boolean selectsTeam) { throw new UnsupportedOperationException(); }
	public boolean excludesTeam() { throw new UnsupportedOperationException(); }
	public void setExcludesTeam(boolean excludesTeam) { throw new UnsupportedOperationException(); }
	public void setEntityType(EntityType<?> entityType) { throw new UnsupportedOperationException(); }
	public void setExcludesEntityType() { throw new UnsupportedOperationException(); }
	public boolean selectsEntityType() { throw new UnsupportedOperationException(); }
	public boolean excludesEntityType() { throw new UnsupportedOperationException(); }
	public boolean selectsScores() { throw new UnsupportedOperationException(); }
	public void setSelectsScores(boolean selectsScores) { throw new UnsupportedOperationException(); }
	public boolean selectsAdvancements() { throw new UnsupportedOperationException(); }
	public void setSelectsAdvancements(boolean selectsAdvancements) { throw new UnsupportedOperationException(); }
	public EntitySelectorReader() {}
}
