package net.minecraft.recipe.display;

import net.minecraft.item.FuelRegistry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.context.ContextParameterMap;
import net.minecraft.util.context.ContextType;
import net.minecraft.world.World;

public class SlotDisplayContexts {
	public static ContextParameter<FuelRegistry> FUEL_REGISTRY;
	public static ContextParameter<RegistryWrapper.WrapperLookup> REGISTRIES;
	public static ContextType CONTEXT_TYPE;
	public static ContextParameterMap createParameters(World world) { throw new UnsupportedOperationException(); }
}
