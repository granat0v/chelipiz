package net.minecraft.entity.attribute;

import com.google.common.collect.Multimap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class AttributeContainer {
	private Map<RegistryEntry<EntityAttribute>, EntityAttributeInstance> custom;
	private Set<EntityAttributeInstance> tracked;
	private Set<EntityAttributeInstance> pendingUpdate;
	private DefaultAttributeContainer defaultAttributes;
	public AttributeContainer(DefaultAttributeContainer defaultAttributes) { throw new UnsupportedOperationException(); }
	private void updateTrackedStatus(EntityAttributeInstance instance) { throw new UnsupportedOperationException(); }
	public Set<EntityAttributeInstance> getTracked() { throw new UnsupportedOperationException(); }
	public Set<EntityAttributeInstance> getPendingUpdate() { throw new UnsupportedOperationException(); }
	public Collection<EntityAttributeInstance> getAttributesToSend() { throw new UnsupportedOperationException(); }
	public EntityAttributeInstance getCustomInstance(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public boolean hasAttribute(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public boolean hasModifierForAttribute(RegistryEntry<EntityAttribute> attribute, Identifier id) { throw new UnsupportedOperationException(); }
	public double getValue(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public double getBaseValue(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public double getModifierValue(RegistryEntry<EntityAttribute> attribute, Identifier id) { throw new UnsupportedOperationException(); }
	public void addTemporaryModifiers(Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> modifiersMap) { throw new UnsupportedOperationException(); }
	public void removeModifiers(Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> modifiersMap) { throw new UnsupportedOperationException(); }
	public void setFrom(AttributeContainer other) { throw new UnsupportedOperationException(); }
	public void setBaseFrom(AttributeContainer other) { throw new UnsupportedOperationException(); }
	public void addPersistentModifiersFrom(AttributeContainer other) { throw new UnsupportedOperationException(); }
	public boolean resetToBaseValue(RegistryEntry<EntityAttribute> attribute) { throw new UnsupportedOperationException(); }
	public List<EntityAttributeInstance.Packed> pack() { throw new UnsupportedOperationException(); }
	public void unpack(List<EntityAttributeInstance.Packed> packedList) { throw new UnsupportedOperationException(); }
	public AttributeContainer() {}
}
