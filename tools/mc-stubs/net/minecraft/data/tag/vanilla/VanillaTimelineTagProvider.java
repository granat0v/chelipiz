package net.minecraft.data.tag.vanilla;

import net.minecraft.data.DataOutput;
import net.minecraft.data.tag.SimpleTagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TimelineTags;
import net.minecraft.world.attribute.timeline.Timeline;
import net.minecraft.world.attribute.timeline.Timelines;
import java.util.concurrent.CompletableFuture;

public class VanillaTimelineTagProvider extends SimpleTagProvider<Timeline> {
	public VanillaTimelineTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	protected void configure(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public VanillaTimelineTagProvider() {}
}
