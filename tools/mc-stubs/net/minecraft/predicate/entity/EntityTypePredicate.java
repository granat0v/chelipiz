package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;

public record EntityTypePredicate(RegistryEntryList<EntityType<?>> types) {
	public static Codec<EntityTypePredicate> CODEC;
	public static EntityTypePredicate create(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, EntityType<?> type) { throw new UnsupportedOperationException(); }
	public static EntityTypePredicate create(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, TagKey<EntityType<?>> tag) { throw new UnsupportedOperationException(); }
	public boolean matches(EntityType<?> type) { throw new UnsupportedOperationException(); }
}
