package net.minecraft.client.render.item.property.numeric;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import org.jspecify.annotations.Nullable;

public class CompassProperty implements NumericProperty {
	public static MapCodec<CompassProperty> CODEC;
	private CompassState state;
	public CompassProperty(boolean wobble, CompassState.Target target) { throw new UnsupportedOperationException(); }
	public CompassProperty(CompassState state) { throw new UnsupportedOperationException(); }
	public float getValue(ItemStack stack, ClientWorld world, HeldItemContext context, int seed) { throw new UnsupportedOperationException(); }
	public MapCodec<CompassProperty> getCodec() { throw new UnsupportedOperationException(); }
	public CompassProperty() {}
}
