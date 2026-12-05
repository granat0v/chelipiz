package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.jspecify.annotations.Nullable;

public record MainHandProperty() implements SelectProperty<Arm> {
	public static Codec<Arm> VALUE_CODEC;
	public static SelectProperty.Type<MainHandProperty, Arm> TYPE;
	public Arm getValue(ItemStack itemStack, ClientWorld clientWorld, LivingEntity livingEntity, int i, ItemDisplayContext itemDisplayContext) { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<MainHandProperty, Arm> getType() { throw new UnsupportedOperationException(); }
	public Codec<Arm> valueCodec() { throw new UnsupportedOperationException(); }
}
