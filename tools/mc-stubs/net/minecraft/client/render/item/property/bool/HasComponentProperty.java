package net.minecraft.client.render.item.property.bool;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import org.jspecify.annotations.Nullable;

public record HasComponentProperty(ComponentType<?> componentType, boolean ignoreDefault) implements BooleanProperty {
	public static MapCodec<HasComponentProperty> CODEC;
	public boolean test(ItemStack stack, ClientWorld world, LivingEntity entity, int seed, ItemDisplayContext displayContext) { throw new UnsupportedOperationException(); }
	public MapCodec<HasComponentProperty> getCodec() { throw new UnsupportedOperationException(); }
}
