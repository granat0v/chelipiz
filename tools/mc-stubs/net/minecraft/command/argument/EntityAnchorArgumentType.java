package net.minecraft.command.argument;

import com.google.common.collect.Maps;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;

public class EntityAnchorArgumentType implements ArgumentType<EntityAnchorArgumentType.EntityAnchor> {
	private static Collection<String> EXAMPLES;
	private static DynamicCommandExceptionType INVALID_ANCHOR_EXCEPTION;
	public static EntityAnchorArgumentType.EntityAnchor getEntityAnchor(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public static EntityAnchorArgumentType entityAnchor() { throw new UnsupportedOperationException(); }
	public EntityAnchorArgumentType.EntityAnchor parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static enum EntityAnchor {
		FEET, EYES;
		EntityAnchor() {}
		static Map<String, EntityAnchorArgumentType.EntityAnchor> ANCHORS;
		private String id;
		private BiFunction<Vec3d, Entity, Vec3d> offset;
		EntityAnchor(String id, BiFunction<Vec3d, Entity, Vec3d> offset) { throw new UnsupportedOperationException(); }
		public static EntityAnchorArgumentType.EntityAnchor fromId(String id) { throw new UnsupportedOperationException(); }
		public Vec3d positionAt(Entity entity) { throw new UnsupportedOperationException(); }
		public Vec3d positionAt(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	}
}
