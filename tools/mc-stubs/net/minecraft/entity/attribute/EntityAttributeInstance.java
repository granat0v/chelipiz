package net.minecraft.entity.attribute;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

public class EntityAttributeInstance {
	private RegistryEntry<EntityAttribute> type;
	private Map<EntityAttributeModifier.Operation, Map<Identifier, EntityAttributeModifier>> operationToModifiers;
	private Map<Identifier, EntityAttributeModifier> idToModifiers;
	private Map<Identifier, EntityAttributeModifier> persistentModifiers;
	private Consumer<EntityAttributeInstance> updateCallback;
	private double baseValue;
	private boolean dirty;
	private double value;
	public EntityAttributeInstance(RegistryEntry<EntityAttribute> type, Consumer<EntityAttributeInstance> updateCallback) { throw new UnsupportedOperationException(); }
	public RegistryEntry<EntityAttribute> getAttribute() { throw new UnsupportedOperationException(); }
	public double getBaseValue() { throw new UnsupportedOperationException(); }
	public void setBaseValue(double baseValue) { throw new UnsupportedOperationException(); }
	Map<Identifier, EntityAttributeModifier> getModifiers(EntityAttributeModifier.Operation operation) { throw new UnsupportedOperationException(); }
	public Set<EntityAttributeModifier> getModifiers() { throw new UnsupportedOperationException(); }
	public Set<EntityAttributeModifier> getPersistentModifiers() { throw new UnsupportedOperationException(); }
	public EntityAttributeModifier getModifier(Identifier id) { throw new UnsupportedOperationException(); }
	public boolean hasModifier(Identifier id) { throw new UnsupportedOperationException(); }
	private void addModifier(EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
	public void updateModifier(EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
	public void addTemporaryModifier(EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
	public void overwritePersistentModifier(EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
	public void addPersistentModifier(EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
	public void addPersistentModifiers(Collection<EntityAttributeModifier> modifiers) { throw new UnsupportedOperationException(); }
	protected void onUpdate() { throw new UnsupportedOperationException(); }
	public void removeModifier(EntityAttributeModifier modifier) { throw new UnsupportedOperationException(); }
	public boolean removeModifier(Identifier id) { throw new UnsupportedOperationException(); }
	public void clearModifiers() { throw new UnsupportedOperationException(); }
	public double getValue() { throw new UnsupportedOperationException(); }
	private double computeValue() { throw new UnsupportedOperationException(); }
	private Collection<EntityAttributeModifier> getModifiersByOperation(EntityAttributeModifier.Operation operation) { throw new UnsupportedOperationException(); }
	public void setFrom(EntityAttributeInstance other) { throw new UnsupportedOperationException(); }
	public Packed pack() { throw new UnsupportedOperationException(); }
	public void unpack(Packed packed) { throw new UnsupportedOperationException(); }
	public record Packed(RegistryEntry<EntityAttribute> attribute, double baseValue, List<EntityAttributeModifier> modifiers) {
		public static Codec<Packed> CODEC;
		public static Codec<List<Packed>> LIST_CODEC;
	}
	public EntityAttributeInstance() {}
}
