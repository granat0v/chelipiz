package net.minecraft.client.render.item.property.bool;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public record CarriedProperty() implements BooleanProperty {
	public static MapCodec<CarriedProperty> CODEC;
	public boolean test(ItemStack stack, ClientWorld world, LivingEntity entity, int seed, ItemDisplayContext displayContext) { throw new UnsupportedOperationException(); }
	public MapCodec<CarriedProperty> getCodec() { throw new UnsupportedOperationException(); }
}
