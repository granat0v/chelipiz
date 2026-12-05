package net.minecraft.server.command;

import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Collection;

public class EffectCommand {
	private static SimpleCommandExceptionType GIVE_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType CLEAR_EVERYTHING_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType CLEAR_SPECIFIC_FAILED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static int executeGive(ServerCommandSource source, Collection<? extends Entity> targets, RegistryEntry<StatusEffect> statusEffect, Integer seconds, int amplifier, boolean showParticles) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeClear(ServerCommandSource source, Collection<? extends Entity> targets) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeClear(ServerCommandSource source, Collection<? extends Entity> targets, RegistryEntry<StatusEffect> statusEffect) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
