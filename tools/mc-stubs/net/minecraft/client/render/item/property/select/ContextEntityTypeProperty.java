package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import org.jspecify.annotations.Nullable;

public record ContextEntityTypeProperty() implements SelectProperty<RegistryKey<EntityType<?>>> {
	public static Codec<RegistryKey<EntityType<?>>> VALUE_CODEC;
	public static SelectProperty.Type<ContextEntityTypeProperty, RegistryKey<EntityType<?>>> TYPE;
	public RegistryKey<EntityType<?>> getValue(ItemStack itemStack, ClientWorld clientWorld, LivingEntity livingEntity, int i, ItemDisplayContext itemDisplayContext) { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<ContextEntityTypeProperty, RegistryKey<EntityType<?>>> getType() { throw new UnsupportedOperationException(); }
	public Codec<RegistryKey<EntityType<?>>> valueCodec() { throw new UnsupportedOperationException(); }
}
