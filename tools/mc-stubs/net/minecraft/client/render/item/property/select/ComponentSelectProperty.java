package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.model.SelectItemModel;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import org.jspecify.annotations.Nullable;

public record ComponentSelectProperty<T>(ComponentType<T> componentType) implements SelectProperty<T> {
	private static SelectProperty.Type<? extends ComponentSelectProperty<?>, ?> TYPE;
	private static <T>SelectProperty.Type<ComponentSelectProperty<T>, T> createType() { throw new UnsupportedOperationException(); }
	public static <T>SelectProperty.Type<ComponentSelectProperty<T>, T> getTypeInstance() { throw new UnsupportedOperationException(); }
	public T getValue(ItemStack stack, ClientWorld world, LivingEntity user, int seed, ItemDisplayContext displayContext) { throw new UnsupportedOperationException(); }
	public SelectProperty.Type<ComponentSelectProperty<T>, T> getType() { throw new UnsupportedOperationException(); }
	public Codec<T> valueCodec() { throw new UnsupportedOperationException(); }
}
