package net.minecraft.client.render.item.tint;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;

public record ConstantTintSource(int value) implements TintSource {
	public static MapCodec<ConstantTintSource> CODEC;
	public int getTint(ItemStack stack, ClientWorld world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public MapCodec<ConstantTintSource> getCodec() { throw new UnsupportedOperationException(); }
}
