package net.minecraft.server.network;

import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
import net.minecraft.network.packet.s2c.config.DynamicRegistriesS2CPacket;
import net.minecraft.network.packet.s2c.config.SelectKnownPacksS2CPacket;
import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.SerializableRegistries;
import net.minecraft.registry.ServerDynamicRegistryType;
import net.minecraft.registry.VersionedIdentifier;
import net.minecraft.registry.tag.TagPacketSerializer;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public class SynchronizeRegistriesTask implements ServerPlayerConfigurationTask {
	public static ServerPlayerConfigurationTask.Key KEY;
	private List<VersionedIdentifier> knownPacks;
	private CombinedDynamicRegistries<ServerDynamicRegistryType> registries;
	public SynchronizeRegistriesTask(List<VersionedIdentifier> knownPacks, CombinedDynamicRegistries<ServerDynamicRegistryType> registries) { throw new UnsupportedOperationException(); }
	public void sendPacket(Consumer<Packet<?>> sender) { throw new UnsupportedOperationException(); }
	private void syncRegistryAndTags(Consumer<Packet<?>> sender, Set<VersionedIdentifier> commonKnownPacks) { throw new UnsupportedOperationException(); }
	public void onSelectKnownPacks(List<VersionedIdentifier> clientKnownPacks, Consumer<Packet<?>> sender) { throw new UnsupportedOperationException(); }
	public ServerPlayerConfigurationTask.Key getKey() { throw new UnsupportedOperationException(); }
	public SynchronizeRegistriesTask() {}
}
