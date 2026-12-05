package net.minecraft.client.render.item.property.numeric;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import org.jspecify.annotations.Nullable;

public record CooldownProperty() implements NumericProperty {
	public static MapCodec<CooldownProperty> CODEC;
	public float getValue(ItemStack stack, ClientWorld world, HeldItemContext context, int seed) { throw new UnsupportedOperationException(); }
	public MapCodec<CooldownProperty> getCodec() { throw new UnsupportedOperationException(); }
}
