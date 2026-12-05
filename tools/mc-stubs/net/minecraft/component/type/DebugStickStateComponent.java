package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.state.property.Property;
import net.minecraft.util.Util;
import java.util.Map;

public record DebugStickStateComponent(Map<RegistryEntry<Block>, Property<?>> properties) {
	public static DebugStickStateComponent DEFAULT;
	public static Codec<DebugStickStateComponent> CODEC;
	public DebugStickStateComponent with(RegistryEntry<Block> block, Property<?> property) { throw new UnsupportedOperationException(); }
	private static Map<RegistryEntry<Block>, Property<?>> castMap(Map<?, ?> map) { throw new UnsupportedOperationException(); }
}
