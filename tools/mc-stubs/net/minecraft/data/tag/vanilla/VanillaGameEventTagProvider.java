package net.minecraft.data.tag.vanilla;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.data.DataOutput;
import net.minecraft.data.tag.SimpleTagProvider;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.GameEventTags;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.Vibrations;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class VanillaGameEventTagProvider extends SimpleTagProvider<GameEvent> {
	static List<RegistryKey<GameEvent>> BASIC_GAME_EVENTS;
	public VanillaGameEventTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	protected void configure(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public VanillaGameEventTagProvider() {}
}
