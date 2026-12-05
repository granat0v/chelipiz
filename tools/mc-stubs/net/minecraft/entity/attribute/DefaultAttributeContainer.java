package net.minecraft.entity.attribute;

import com.google.common.collect.ImmutableMap;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Consumer;

public class DefaultAttributeContainer {
	private Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance> instances;
	public DefaultAttributeContainer(Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance> instances) { throw new UnsupportedOperationException(); }
	private EntityAttributeInstance require(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public double getValue(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public double getBaseValue(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public double getModifierValue(RegistryEntry<EntityAttribute> attribute, Identifier id) { throw new UnsupportedOperationException(); }
	public EntityAttributeInstance createOverride(Consumer<EntityAttributeInstance> updateCallback, RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	public boolean has(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public boolean hasModifier(RegistryEntry<EntityAttribute> attribute, Identifier id) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private ImmutableMap.Builder<RegistryEntry<EntityAttribute>, EntityAttributeInstance> instances;
		private boolean unmodifiable;
		private EntityAttributeInstance checkedAdd(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
		public Builder add(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
		public Builder add(RegistryEntry<EntityAttribute> attribute, double baseValue) { throw new UnsupportedOperationException(); }
		public DefaultAttributeContainer build() { throw new UnsupportedOperationException(); }
	}
	public DefaultAttributeContainer() {}
}
