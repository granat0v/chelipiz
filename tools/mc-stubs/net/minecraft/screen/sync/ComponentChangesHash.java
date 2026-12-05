package net.minecraft.screen.sync;

import net.minecraft.component.Component;
import net.minecraft.component.ComponentChanges;
import net.minecraft.component.ComponentType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public record ComponentChangesHash(Map<ComponentType<?>, Integer> addedComponents, Set<ComponentType<?>> removedComponents) {
	public static PacketCodec<RegistryByteBuf, ComponentChangesHash> PACKET_CODEC;
	public static ComponentChangesHash fromComponents(ComponentChanges changes, ComponentHasher hasher) { throw new UnsupportedOperationException(); }
	public boolean hashEquals(ComponentChanges changes, ComponentHasher hasher) { throw new UnsupportedOperationException(); }
	public interface ComponentHasher extends Function<Component<?>, Integer> {
	}
}
