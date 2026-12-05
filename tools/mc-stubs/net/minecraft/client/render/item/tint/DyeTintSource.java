package net.minecraft.client.render.item.tint;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;

public record DyeTintSource(int defaultColor) implements TintSource {
	public static MapCodec<DyeTintSource> CODEC;
	public int getTint(ItemStack stack, ClientWorld world, LivingEntity user) { throw new UnsupportedOperationException(); }
	public MapCodec<DyeTintSource> getCodec() { throw new UnsupportedOperationException(); }
}
