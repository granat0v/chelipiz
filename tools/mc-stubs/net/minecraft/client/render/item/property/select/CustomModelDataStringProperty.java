package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;

public record CustomModelDataStringProperty(int index) implements SelectProperty<String> {
	public static PrimitiveCodec<String> VALUE_CODEC;
	public static SelectProperty.Type<CustomModelDataStringProperty, String> TYPE;
	public String getValue(ItemStack itemStack, ClientWorld clientWorld, LivingEntity livingEntity, int i, ItemDisplayContext itemDisplayContext) { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<CustomModelDataStringProperty, String> getType() { throw new UnsupportedOperationException(); }
	public Codec<String> valueCodec() { throw new UnsupportedOperationException(); }
}
