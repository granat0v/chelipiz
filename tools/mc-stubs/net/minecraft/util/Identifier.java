package net.minecraft.util;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.function.UnaryOperator;

public final class Identifier implements Comparable<Identifier> {
	public static Codec<Identifier> CODEC;
	public static PacketCodec<ByteBuf, Identifier> PACKET_CODEC;
	public static SimpleCommandExceptionType COMMAND_EXCEPTION;
	public static char NAMESPACE_SEPARATOR;
	public static String DEFAULT_NAMESPACE;
	public static String REALMS_NAMESPACE;
	private String namespace;
	private String path;
	public Identifier(String namespace, String path) { throw new UnsupportedOperationException(); }
	private static Identifier ofValidated(String namespace, String path) { throw new UnsupportedOperationException(); }
	public static Identifier of(String namespace, String path) { throw new UnsupportedOperationException(); }
	public static Identifier of(String id) { throw new UnsupportedOperationException(); }
	public static Identifier ofVanilla(String path) { throw new UnsupportedOperationException(); }
	public static Identifier tryParse(String id) { throw new UnsupportedOperationException(); }
	public static Identifier tryParse(String namespace, String path) { throw new UnsupportedOperationException(); }
	public static Identifier splitOn(String id, char delimiter) { throw new UnsupportedOperationException(); }
	public static Identifier trySplitOn(String id, char delimiter) { throw new UnsupportedOperationException(); }
	public static DataResult<Identifier> validate(String id) { throw new UnsupportedOperationException(); }
	public String getPath() { throw new UnsupportedOperationException(); }
	public String getNamespace() { throw new UnsupportedOperationException(); }
	public Identifier withPath(String newPath) { throw new UnsupportedOperationException(); }
	public Identifier withPath(UnaryOperator<String> pathFunction) { throw new UnsupportedOperationException(); }
	public Identifier withPrefixedPath(String prefix) { throw new UnsupportedOperationException(); }
	public Identifier withSuffixedPath(String suffix) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public int compareTo(Identifier other) { throw new UnsupportedOperationException(); }
	public String toUnderscoreSeparatedString() { throw new UnsupportedOperationException(); }
	public String toTranslationKey() { throw new UnsupportedOperationException(); }
	public String toShortTranslationKey() { throw new UnsupportedOperationException(); }
	public String toShortString() { throw new UnsupportedOperationException(); }
	public String toTranslationKey(String prefix) { throw new UnsupportedOperationException(); }
	public String toTranslationKey(String prefix, String suffix) { throw new UnsupportedOperationException(); }
	private static String readString(StringReader reader) { throw new UnsupportedOperationException(); }
	public static Identifier fromCommandInput(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Identifier fromCommandInputNonEmpty(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static boolean isCharValid(char character) { throw new UnsupportedOperationException(); }
	public static boolean isPathValid(String path) { throw new UnsupportedOperationException(); }
	public static boolean isNamespaceValid(String namespace) { throw new UnsupportedOperationException(); }
	private static String validateNamespace(String namespace, String path) { throw new UnsupportedOperationException(); }
	public static boolean isPathCharacterValid(char character) { throw new UnsupportedOperationException(); }
	private static boolean isNamespaceCharacterValid(char character) { throw new UnsupportedOperationException(); }
	private static String validatePath(String namespace, String path) { throw new UnsupportedOperationException(); }
	public Identifier() {}
}
