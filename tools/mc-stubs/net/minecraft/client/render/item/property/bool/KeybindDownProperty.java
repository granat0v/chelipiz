package net.minecraft.client.render.item.property.bool;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;

public record KeybindDownProperty(KeyBinding keybind) implements BooleanProperty {
	private static Codec<KeyBinding> KEY_BINDING_CODEC;
	public static MapCodec<KeybindDownProperty> CODEC;
	public boolean test(ItemStack stack, ClientWorld world, LivingEntity entity, int seed, ItemDisplayContext displayContext) { throw new UnsupportedOperationException(); }
	public MapCodec<KeybindDownProperty> getCodec() { throw new UnsupportedOperationException(); }
}
