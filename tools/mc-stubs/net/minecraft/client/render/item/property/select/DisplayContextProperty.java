package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public record DisplayContextProperty() implements SelectProperty<ItemDisplayContext> {
	public static Codec<ItemDisplayContext> VALUE_CODEC;
	public static SelectProperty.Type<DisplayContextProperty, ItemDisplayContext> TYPE;
	public ItemDisplayContext getValue(ItemStack itemStack, ClientWorld clientWorld, LivingEntity livingEntity, int i, ItemDisplayContext itemDisplayContext) { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<DisplayContextProperty, ItemDisplayContext> getType() { throw new UnsupportedOperationException(); }
	public Codec<ItemDisplayContext> valueCodec() { throw new UnsupportedOperationException(); }
}
