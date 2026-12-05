package net.minecraft.fluid;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class Fluids {
	public static Fluid EMPTY;
	public static FlowableFluid FLOWING_WATER;
	public static FlowableFluid WATER;
	public static FlowableFluid FLOWING_LAVA;
	public static FlowableFluid LAVA;
	private static <T extends Fluid>T register(String id, T value) { throw new UnsupportedOperationException(); }
}
