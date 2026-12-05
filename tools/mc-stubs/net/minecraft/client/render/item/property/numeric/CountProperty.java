package net.minecraft.client.render.item.property.numeric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public record CountProperty(boolean normalize) implements NumericProperty {
	public static MapCodec<CountProperty> CODEC;
	public float getValue(ItemStack stack, ClientWorld world, HeldItemContext context, int seed) { throw new UnsupportedOperationException(); }
	public MapCodec<CountProperty> getCodec() { throw new UnsupportedOperationException(); }
}
