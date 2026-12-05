package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.potion.Potion;
import net.minecraft.predicate.component.ComponentPredicate;
import net.minecraft.predicate.component.ComponentSubPredicate;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import java.util.Optional;

public record PotionContentsPredicate(RegistryEntryList<Potion> potions) implements ComponentSubPredicate<PotionContentsComponent> {
	public static Codec<PotionContentsPredicate> CODEC;
	public static ComponentPredicate potionContents(RegistryEntryList<Potion> potions) { throw new UnsupportedOperationException(); }
	public ComponentType<PotionContentsComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(PotionContentsComponent component) { throw new UnsupportedOperationException(); }
}
