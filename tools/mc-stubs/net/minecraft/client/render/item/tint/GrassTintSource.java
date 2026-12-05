package net.minecraft.client.render.item.tint;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.world.biome.GrassColors;
import org.jspecify.annotations.Nullable;

public record GrassTintSource(float temperature, float downfall) implements TintSource {
	public static MapCodec<GrassTintSource> CODEC;
	public int getTint(ItemStack stack, ClientWorld world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public MapCodec<GrassTintSource> getCodec() { throw new UnsupportedOperationException(); }
}
