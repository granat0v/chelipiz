package net.minecraft.client.render.item.property.select;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.model.SelectItemModel;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.Collectors;

public interface SelectProperty<T> {
	T getValue(ItemStack stack, ClientWorld world, LivingEntity user, int seed, ItemDisplayContext displayContext);
	Codec<T> valueCodec();
	SelectProperty.Type<? extends SelectProperty<T>, T> getType();
	record Type<P, T>(MapCodec<SelectItemModel.UnbakedSwitch<P, T>> switchCodec) {
		public static <P extends SelectProperty<T>, T>SelectProperty.Type<P, T> create(MapCodec<P> propertyCodec, Codec<T> valueCodec) { throw new UnsupportedOperationException(); }
		public static <T>MapCodec<List<SelectItemModel.SwitchCase<T>>> createCaseListCodec(Codec<T> conditionCodec) { throw new UnsupportedOperationException(); }
		private static <T>DataResult<List<SelectItemModel.SwitchCase<T>>> validateCases(List<SelectItemModel.SwitchCase<T>> cases) { throw new UnsupportedOperationException(); }
	}
}
