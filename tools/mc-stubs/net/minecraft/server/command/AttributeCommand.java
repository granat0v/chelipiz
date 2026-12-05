package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.command.argument.RegistryEntryReferenceArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.stream.Stream;

public class AttributeCommand {
	private static DynamicCommandExceptionType ENTITY_FAILED_EXCEPTION;
	private static Dynamic2CommandExceptionType NO_ATTRIBUTE_EXCEPTION;
	private static Dynamic3CommandExceptionType NO_MODIFIER_EXCEPTION;
	private static Dynamic3CommandExceptionType MODIFIER_ALREADY_PRESENT_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static EntityAttributeInstance getAttributeInstance(Entity entity, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static LivingEntity getLivingEntity(Entity entity) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static LivingEntity getLivingEntityWithAttribute(Entity entity, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeValueGet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, double multiplier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeBaseValueGet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, double multiplier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifierValueGet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, Identifier id, double multiplier) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static Stream<Identifier> streamModifiers(Entity target, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeBaseValueSet(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, double value) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeResetToBaseValue(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifierAdd(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, Identifier id, double value, EntityAttributeModifier.Operation operation) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeModifierRemove(ServerCommandSource source, Entity target, RegistryEntry<EntityAttribute> attribute, Identifier id) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static Text getName(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
}
