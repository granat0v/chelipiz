package net.minecraft.client.render.item.property.numeric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import org.jspecify.annotations.Nullable;

public record UseDurationProperty(boolean remaining) implements NumericProperty {
	public static MapCodec<UseDurationProperty> CODEC;
	public float getValue(ItemStack stack, ClientWorld world, HeldItemContext context, int seed) { throw new UnsupportedOperationException(); }
	public MapCodec<UseDurationProperty> getCodec() { throw new UnsupportedOperationException(); }
	public static int getTicksUsedSoFar(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
}
