package net.minecraft.loot.slot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public interface SlotSources {
	public static final Codec<SlotSource> BASE_CODEC = null;
	public static final Codec<SlotSource> CODEC = null;
	static MapCodec<? extends SlotSource> registerAndGetDefault(Registry<MapCodec<? extends SlotSource>> registry) { throw new UnsupportedOperationException(); }
	static Function<LootContext, ItemStream> concat(Collection<? extends SlotSource> sources) { throw new UnsupportedOperationException(); }
}
