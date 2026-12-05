package net.minecraft.registry.tag;

import net.minecraft.item.Instrument;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public interface InstrumentTags {
	public static final TagKey<Instrument> REGULAR_GOAT_HORNS = null;
	public static final TagKey<Instrument> SCREAMING_GOAT_HORNS = null;
	public static final TagKey<Instrument> GOAT_HORNS = null;
	private static TagKey<Instrument> of(String id) { throw new UnsupportedOperationException(); }
}
