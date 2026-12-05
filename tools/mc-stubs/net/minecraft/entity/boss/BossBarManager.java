package net.minecraft.entity.boss;

import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.Map;

public class BossBarManager {
	private static Logger LOGGER;
	private static Codec<Map<Identifier, CommandBossBar.Serialized>> CODEC;
	private Map<Identifier, CommandBossBar> commandBossBars;
	public CommandBossBar get(Identifier id) { throw new UnsupportedOperationException(); }
	public CommandBossBar add(Identifier id, Text displayName) { throw new UnsupportedOperationException(); }
	public void remove(CommandBossBar bossBar) { throw new UnsupportedOperationException(); }
	public Collection<Identifier> getIds() { throw new UnsupportedOperationException(); }
	public Collection<CommandBossBar> getAll() { throw new UnsupportedOperationException(); }
	public NbtCompound toNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void onPlayerConnect(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onPlayerDisconnect(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
}
