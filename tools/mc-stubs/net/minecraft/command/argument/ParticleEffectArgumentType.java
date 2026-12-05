package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringNbtReader;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class ParticleEffectArgumentType implements ArgumentType<ParticleEffect> {
	private static Collection<String> EXAMPLES;
	public static DynamicCommandExceptionType UNKNOWN_PARTICLE_EXCEPTION;
	public static DynamicCommandExceptionType INVALID_OPTIONS_EXCEPTION;
	private RegistryWrapper.WrapperLookup registries;
	private static StringNbtReader<?> SNBT_READER;
	public ParticleEffectArgumentType(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public static ParticleEffectArgumentType particleEffect(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public static ParticleEffect getParticle(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public ParticleEffect parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static ParticleEffect readParameters(StringReader reader, RegistryWrapper.WrapperLookup registries) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static ParticleType<?> getType(StringReader reader, RegistryWrapper<ParticleType<?>> registryWrapper) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static <T extends ParticleEffect, O>T readParameters(StringNbtReader<O> snbtReader, StringReader reader, ParticleType<T> particleType, RegistryWrapper.WrapperLookup registries) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public ParticleEffectArgumentType() {}
}
