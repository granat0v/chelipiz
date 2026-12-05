package net.minecraft.block;

import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import org.apache.commons.lang3.function.TriFunction;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

public record CopperBlockSet(Block unaffected, Block exposed, Block weathered, Block oxidized, Block waxed, Block waxedExposed, Block waxedWeathered, Block waxedOxidized) {
	public static <WaxedBlock extends Block, WeatheringBlock extends Block & Oxidizable>CopperBlockSet create(String baseId, TriFunction<String, Function<AbstractBlock.Settings, Block>, AbstractBlock.Settings, Block> registerFunction, Function<AbstractBlock.Settings, WaxedBlock> waxedBlockFactory, BiFunction<Oxidizable.OxidationLevel, AbstractBlock.Settings, WeatheringBlock> unwaxedBlockFactory, Function<Oxidizable.OxidationLevel, AbstractBlock.Settings> settingsFromOxidationLevel) { throw new UnsupportedOperationException(); }
	public ImmutableBiMap<Block, Block> getOxidizingMap() { throw new UnsupportedOperationException(); }
	public ImmutableBiMap<Block, Block> getWaxingMap() { throw new UnsupportedOperationException(); }
	public ImmutableList<Block> getAll() { throw new UnsupportedOperationException(); }
	public void forEach(Consumer<Block> consumer) { throw new UnsupportedOperationException(); }
}
