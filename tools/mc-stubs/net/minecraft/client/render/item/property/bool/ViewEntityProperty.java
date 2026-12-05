package net.minecraft.client.render.item.property.bool;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public record ViewEntityProperty() implements BooleanProperty {
	public static MapCodec<ViewEntityProperty> CODEC;
	public boolean test(ItemStack stack, ClientWorld world, LivingEntity entity, int seed, ItemDisplayContext displayContext) { throw new UnsupportedOperationException(); }
	public MapCodec<ViewEntityProperty> getCodec() { throw new UnsupportedOperationException(); }
}
