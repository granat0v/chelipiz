package net.minecraft.registry.entry;

import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.VersionedIdentifier;
import java.util.Optional;

public record RegistryEntryInfo(Optional<VersionedIdentifier> knownPackInfo, Lifecycle lifecycle) {
}
