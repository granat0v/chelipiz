package net.minecraft.command;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.predicate.NumberRange;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.Util;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class EntitySelector {
	public static int MAX_VALUE;
	public static BiConsumer<Vec3d, List<? extends Entity>> ARBITRARY;
	private static TypeFilter<Entity, ?> PASSTHROUGH_FILTER;
	private int limit;
	private boolean includesNonPlayers;
	private boolean localWorldOnly;
	private List<Predicate<Entity>> predicates;
	private NumberRange.DoubleRange distance;
	private Function<Vec3d, Vec3d> positionOffset;
	private Box box;
	private BiConsumer<Vec3d, List<? extends Entity>> sorter;
	private boolean senderOnly;
	private String playerName;
	private UUID uuid;
	private TypeFilter<Entity, ?> entityFilter;
	private boolean usesAt;
	public EntitySelector(int count, boolean includesNonPlayers, boolean localWorldOnly, List<Predicate<Entity>> predicates, NumberRange.DoubleRange distance, Function<Vec3d, Vec3d> positionOffset, Box box, BiConsumer<Vec3d, List<? extends Entity>> sorter, boolean senderOnly, String playerName, UUID uuid, EntityType<?> type, boolean usesAt) { throw new UnsupportedOperationException(); }
	public int getLimit() { throw new UnsupportedOperationException(); }
	public boolean includesNonPlayers() { throw new UnsupportedOperationException(); }
	public boolean isSenderOnly() { throw new UnsupportedOperationException(); }
	public boolean isLocalWorldOnly() { throw new UnsupportedOperationException(); }
	public boolean usesAt() { throw new UnsupportedOperationException(); }
	private void checkSourcePermission(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Entity getEntity(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public List<? extends Entity> getEntities(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private void appendEntitiesFromWorld(List<Entity> entities, ServerWorld world, Box box, Predicate<Entity> predicate) { throw new UnsupportedOperationException(); }
	private int getAppendLimit() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayer(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public List<ServerPlayerEntity> getPlayers(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private Box getOffsetBox(Vec3d offset) { throw new UnsupportedOperationException(); }
	private Predicate<Entity> getPositionPredicate(Vec3d pos, Box box, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	private <T extends Entity>List<T> getEntities(Vec3d pos, List<T> entities) { throw new UnsupportedOperationException(); }
	public static Text getNames(List<? extends Entity> entities) { throw new UnsupportedOperationException(); }
	public EntitySelector() {}
}
