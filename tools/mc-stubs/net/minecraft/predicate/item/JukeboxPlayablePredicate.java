package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.JukeboxPlayableComponent;
import net.minecraft.predicate.component.ComponentSubPredicate;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import java.util.Optional;

public record JukeboxPlayablePredicate(Optional<RegistryEntryList<JukeboxSong>> song) implements ComponentSubPredicate<JukeboxPlayableComponent> {
	public static Codec<JukeboxPlayablePredicate> CODEC;
	public static JukeboxPlayablePredicate empty() { throw new UnsupportedOperationException(); }
	public ComponentType<JukeboxPlayableComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(JukeboxPlayableComponent component) { throw new UnsupportedOperationException(); }
}
