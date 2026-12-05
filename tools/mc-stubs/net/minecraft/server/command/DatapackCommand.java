package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Error;
import com.mojang.serialization.JsonOps;
import net.minecraft.SharedConstants;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.TextArgumentType;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.metadata.PackResourceMetadata;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.WorldSavePath;
import net.minecraft.util.path.PathUtil;
import org.slf4j.Logger;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DatapackCommand {
	private static Logger LOGGER;
	private static DynamicCommandExceptionType UNKNOWN_DATAPACK_EXCEPTION;
	private static DynamicCommandExceptionType ALREADY_ENABLED_EXCEPTION;
	private static DynamicCommandExceptionType ALREADY_DISABLED_EXCEPTION;
	private static DynamicCommandExceptionType CANNOT_DISABLE_FEATURE_EXCEPTION;
	private static Dynamic2CommandExceptionType NO_FLAGS_EXCEPTION;
	private static DynamicCommandExceptionType INVALID_NAME_EXCEPTION;
	private static DynamicCommandExceptionType INVALID_FULL_NAME_EXCEPTION;
	private static DynamicCommandExceptionType ALREADY_EXISTS_EXCEPTION;
	private static Dynamic2CommandExceptionType METADATA_ENCODE_FAILURE_EXCEPTION;
	private static DynamicCommandExceptionType IO_FAILURE_EXCEPTION;
	private static SuggestionProvider<ServerCommandSource> ENABLED_CONTAINERS_SUGGESTION_PROVIDER;
	private static SuggestionProvider<ServerCommandSource> DISABLED_CONTAINERS_SUGGESTION_PROVIDER;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static int executeCreate(ServerCommandSource source, String id, Text description) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeEnable(ServerCommandSource source, ResourcePackProfile container, DatapackCommand.PackAdder packAdder) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeDisable(ServerCommandSource source, ResourcePackProfile container) { throw new UnsupportedOperationException(); }
	private static int executeList(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeListAvailable(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeListEnabled(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static ResourcePackProfile getPackContainer(CommandContext<ServerCommandSource> context, String name, boolean enable) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	interface PackAdder {
		void apply(List<ResourcePackProfile> profiles, ResourcePackProfile profile) throws CommandSyntaxException;
	}
}
