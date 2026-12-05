package net.minecraft.text;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.command.argument.NbtPathArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtString;
import net.minecraft.registry.RegistryOps;
import net.minecraft.server.command.ServerCommandSource;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class NbtTextContent implements TextContent {
	private static Logger LOGGER;
	public static MapCodec<NbtTextContent> CODEC;
	private boolean interpret;
	private Optional<Text> separator;
	private String rawPath;
	private NbtDataSource dataSource;
	protected NbtPathArgumentType.NbtPath path;
	public NbtTextContent(String rawPath, boolean interpret, Optional<Text> separator, NbtDataSource dataSource) { throw new UnsupportedOperationException(); }
	public NbtTextContent(String rawPath, NbtPathArgumentType.NbtPath path, boolean interpret, Optional<Text> separator, NbtDataSource dataSource) { throw new UnsupportedOperationException(); }
	private static NbtPathArgumentType.NbtPath parsePath(String rawPath) { throw new UnsupportedOperationException(); }
	public String getPath() { throw new UnsupportedOperationException(); }
	public boolean shouldInterpret() { throw new UnsupportedOperationException(); }
	public Optional<Text> getSeparator() { throw new UnsupportedOperationException(); }
	public NbtDataSource getDataSource() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public MutableText parse(ServerCommandSource source, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static String nbtToString(NbtElement nbt) { throw new UnsupportedOperationException(); }
	public MapCodec<NbtTextContent> getCodec() { throw new UnsupportedOperationException(); }
	public NbtTextContent() {}
}
