package net.minecraft.server.command;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic4CommandExceptionType;
import net.minecraft.block.BlockState;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.Vec2ArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class SpreadPlayersCommand {
	private static int MAX_ATTEMPTS;
	private static Dynamic4CommandExceptionType FAILED_TEAMS_EXCEPTION;
	private static Dynamic4CommandExceptionType FAILED_ENTITIES_EXCEPTION;
	private static Dynamic2CommandExceptionType INVALID_HEIGHT_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int execute(ServerCommandSource source, Vec2f center, float spreadDistance, float maxRange, int maxY, boolean respectTeams, Collection<? extends Entity> targets) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int getPileCountRespectingTeams(Collection<? extends Entity> entities) { throw new UnsupportedOperationException(); }
	private static void spread(Vec2f center, double spreadDistance, ServerWorld world, Random random, double minX, double minZ, double maxX, double maxZ, int maxY, SpreadPlayersCommand.Pile[] piles, boolean respectTeams) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static double teleport(Collection<? extends Entity> entities, ServerWorld world, SpreadPlayersCommand.Pile[] piles, int maxY, boolean respectTeams) { throw new UnsupportedOperationException(); }
	private static SpreadPlayersCommand.Pile[] makePiles(Random random, int count, double minX, double minZ, double maxX, double maxZ) { throw new UnsupportedOperationException(); }
	static class Pile {
		public double x;
		public double z;
		double getDistance(SpreadPlayersCommand.Pile other) { throw new UnsupportedOperationException(); }
		void normalize() { throw new UnsupportedOperationException(); }
		double absolute() { throw new UnsupportedOperationException(); }
		public void subtract(SpreadPlayersCommand.Pile other) { throw new UnsupportedOperationException(); }
		public boolean clamp(double minX, double minZ, double maxX, double maxZ) { throw new UnsupportedOperationException(); }
		public int getY(BlockView blockView, int maxY) { throw new UnsupportedOperationException(); }
		public boolean isSafe(BlockView world, int maxY) { throw new UnsupportedOperationException(); }
		public void setPileLocation(Random random, double minX, double minZ, double maxX, double maxZ) { throw new UnsupportedOperationException(); }
	}
}
