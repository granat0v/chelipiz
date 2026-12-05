package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.ColorArgumentType;
import net.minecraft.command.argument.ScoreHolderArgumentType;
import net.minecraft.command.argument.TeamArgumentType;
import net.minecraft.command.argument.TextArgumentType;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import java.util.Collection;
import java.util.Collections;

public class TeamCommand {
	private static SimpleCommandExceptionType ADD_DUPLICATE_EXCEPTION;
	private static SimpleCommandExceptionType EMPTY_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_NAME_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_COLOR_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_FRIENDLY_FIRE_ALREADY_ENABLED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_FRIENDLY_FIRE_ALREADY_DISABLED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_SEE_FRIENDLY_INVISIBLES_ALREADY_ENABLED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_SEE_FRIENDLY_INVISIBLES_ALREADY_DISABLED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_NAMETAG_VISIBILITY_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_DEATH_MESSAGE_VISIBILITY_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType OPTION_COLLISION_RULE_UNCHANGED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static Text getMemberName(Collection<ScoreHolder> members) { throw new UnsupportedOperationException(); }
	private static int executeLeave(ServerCommandSource source, Collection<ScoreHolder> members) { throw new UnsupportedOperationException(); }
	private static int executeJoin(ServerCommandSource source, Team team, Collection<ScoreHolder> members) { throw new UnsupportedOperationException(); }
	private static int executeModifyNametagVisibility(ServerCommandSource source, Team team, AbstractTeam.VisibilityRule visibility) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifyDeathMessageVisibility(ServerCommandSource source, Team team, AbstractTeam.VisibilityRule visibility) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifyCollisionRule(ServerCommandSource source, Team team, AbstractTeam.CollisionRule collisionRule) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifySeeFriendlyInvisibles(ServerCommandSource source, Team team, boolean allowed) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifyFriendlyFire(ServerCommandSource source, Team team, boolean allowed) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifyDisplayName(ServerCommandSource source, Team team, Text displayName) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifyColor(ServerCommandSource source, Team team, Formatting color) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeEmpty(ServerCommandSource source, Team team) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeRemove(ServerCommandSource source, Team team) { throw new UnsupportedOperationException(); }
	private static int executeAdd(ServerCommandSource source, String team) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeAdd(ServerCommandSource source, String team, Text displayName) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeListMembers(ServerCommandSource source, Team team) { throw new UnsupportedOperationException(); }
	private static int executeListTeams(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeModifyPrefix(ServerCommandSource source, Team team, Text prefix) { throw new UnsupportedOperationException(); }
	private static int executeModifySuffix(ServerCommandSource source, Team team, Text suffix) { throw new UnsupportedOperationException(); }
}
