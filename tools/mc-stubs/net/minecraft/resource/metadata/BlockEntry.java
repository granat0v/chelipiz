package net.minecraft.resource.metadata;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.regex.Pattern;

public class BlockEntry {
	public static Codec<BlockEntry> CODEC;
	private Optional<Pattern> namespace;
	private Predicate<String> namespacePredicate;
	private Optional<Pattern> path;
	private Predicate<String> pathPredicate;
	private Predicate<Identifier> identifierPredicate;
	public BlockEntry(Optional<Pattern> namespace, Optional<Pattern> path) { throw new UnsupportedOperationException(); }
	public Predicate<String> getNamespacePredicate() { throw new UnsupportedOperationException(); }
	public Predicate<String> getPathPredicate() { throw new UnsupportedOperationException(); }
	public Predicate<Identifier> getIdentifierPredicate() { throw new UnsupportedOperationException(); }
	public BlockEntry() {}
}
