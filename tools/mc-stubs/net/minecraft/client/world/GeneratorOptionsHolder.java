package net.minecraft.client.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.world.InitialWorldOptions;
import net.minecraft.client.gui.screen.world.WorldCreator;
import net.minecraft.registry.*;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.server.DataPackContents;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.level.WorldGenSettings;
import net.minecraft.world.rule.ServerGameRules;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public record GeneratorOptionsHolder(GeneratorOptions generatorOptions, Registry<DimensionOptions> dimensionOptionsRegistry, DimensionOptionsRegistryHolder selectedDimensions, CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries, DataPackContents dataPackContents, DataConfiguration dataConfiguration, InitialWorldOptions initialWorldCreationOptions) {
	public GeneratorOptionsHolder with(GeneratorOptions generatorOptions, DimensionOptionsRegistryHolder selectedDimensions) { throw new UnsupportedOperationException(); }
	public GeneratorOptionsHolder apply(GeneratorOptionsHolder.Modifier modifier) { throw new UnsupportedOperationException(); }
	public GeneratorOptionsHolder apply(GeneratorOptionsHolder.RegistryAwareModifier modifier) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager.Immutable getCombinedRegistryManager() { throw new UnsupportedOperationException(); }
	public void initializeIndexedFeaturesLists() { throw new UnsupportedOperationException(); }
	public interface Modifier extends UnaryOperator<GeneratorOptions> {
	}
	public interface RegistryAwareModifier extends BiFunction<DynamicRegistryManager.Immutable, DimensionOptionsRegistryHolder, DimensionOptionsRegistryHolder> {
	}
}
