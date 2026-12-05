package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.HungerConstants;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public record FoodComponent(int nutrition, float saturation, boolean canAlwaysEat) implements Consumable {
	public static Codec<FoodComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, FoodComponent> PACKET_CODEC;
	public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private int nutrition;
		private float saturationModifier;
		private boolean canAlwaysEat;
		public FoodComponent.Builder nutrition(int nutrition) { throw new UnsupportedOperationException(); }
		public FoodComponent.Builder saturationModifier(float saturationModifier) { throw new UnsupportedOperationException(); }
		public FoodComponent.Builder alwaysEdible() { throw new UnsupportedOperationException(); }
		public FoodComponent build() { throw new UnsupportedOperationException(); }
	}
}
