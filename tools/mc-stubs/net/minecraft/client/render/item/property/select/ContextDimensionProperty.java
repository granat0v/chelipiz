package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public record ContextDimensionProperty() implements SelectProperty<RegistryKey<World>> {
	public static Codec<RegistryKey<World>> VALUE_CODEC;
	public static SelectProperty.Type<ContextDimensionProperty, RegistryKey<World>> TYPE;
	public RegistryKey<World> getValue(ItemStack itemStack, ClientWorld clientWorld, LivingEntity livingEntity, int i, ItemDisplayContext itemDisplayContext) { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<ContextDimensionProperty, RegistryKey<World>> getType() { throw new UnsupportedOperationException(); }
	public Codec<RegistryKey<World>> valueCodec() { throw new UnsupportedOperationException(); }
}
