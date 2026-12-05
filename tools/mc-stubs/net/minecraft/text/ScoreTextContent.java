package net.minecraft.text;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public record ScoreTextContent(Either<ParsedSelector, String> name, String objective) implements TextContent {
	public static MapCodec<ScoreTextContent> INNER_CODEC;
	public static MapCodec<ScoreTextContent> CODEC;
	public MapCodec<ScoreTextContent> getCodec() { throw new UnsupportedOperationException(); }
	private ScoreHolder getScoreHolder(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private MutableText getScore(ScoreHolder scoreHolder, ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public MutableText parse(ServerCommandSource source, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
