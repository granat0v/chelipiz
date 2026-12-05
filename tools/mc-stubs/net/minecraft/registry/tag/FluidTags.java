package net.minecraft.registry.tag;

import net.minecraft.fluid.Fluid;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class FluidTags {
	public static TagKey<Fluid> WATER;
	public static TagKey<Fluid> LAVA;
	public FluidTags() { throw new UnsupportedOperationException(); }
	private static TagKey<Fluid> of(String id) { throw new UnsupportedOperationException(); }
}
