package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.TextArgumentType;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.raid.Raid;
import net.minecraft.village.raid.RaidManager;
import org.jspecify.annotations.Nullable;

public class RaidCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static int executeGlow(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeSetOmen(ServerCommandSource source, int level) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeSpawnLeader(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeSound(ServerCommandSource source, Text type) { throw new UnsupportedOperationException(); }
	private static int executeStart(ServerCommandSource source, int level) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeStop(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeCheck(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static Raid getRaid(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
}
