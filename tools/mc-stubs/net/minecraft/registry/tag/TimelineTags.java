package net.minecraft.registry.tag;

import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.attribute.timeline.Timeline;

public interface TimelineTags {
	public static final TagKey<Timeline> UNIVERSAL = null;
	public static final TagKey<Timeline> IN_OVERWORLD = null;
	public static final TagKey<Timeline> IN_NETHER = null;
	public static final TagKey<Timeline> IN_END = null;
	private static TagKey<Timeline> of(String name) { throw new UnsupportedOperationException(); }
}
