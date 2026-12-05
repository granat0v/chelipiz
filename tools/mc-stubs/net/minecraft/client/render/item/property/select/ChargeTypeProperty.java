package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.jspecify.annotations.Nullable;

public record ChargeTypeProperty() implements SelectProperty<CrossbowItem.ChargeType> {
	public static Codec<CrossbowItem.ChargeType> VALUE_CODEC;
	public static SelectProperty.Type<ChargeTypeProperty, CrossbowItem.ChargeType> TYPE;
	public CrossbowItem.ChargeType getValue(ItemStack itemStack, ClientWorld clientWorld, LivingEntity livingEntity, int i, ItemDisplayContext itemDisplayContext) { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<ChargeTypeProperty, CrossbowItem.ChargeType> getType() { throw new UnsupportedOperationException(); }
	public Codec<CrossbowItem.ChargeType> valueCodec() { throw new UnsupportedOperationException(); }
}
