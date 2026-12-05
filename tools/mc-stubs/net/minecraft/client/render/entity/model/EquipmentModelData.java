package net.minecraft.client.render.entity.model;

import com.google.common.collect.ImmutableMap.Builder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.EquipmentSlot;
import java.util.function.Function;

public record EquipmentModelData<T>(T head, T chest, T legs, T feet) {
	public T getModelData(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public <U>EquipmentModelData<U> map(Function<? super T, ? extends U> f) { throw new UnsupportedOperationException(); }
	public void addTo(EquipmentModelData<TexturedModelData> texturedModelData, Builder<T, TexturedModelData> builder) { throw new UnsupportedOperationException(); }
	public static <M extends BipedEntityModel<?>>EquipmentModelData<M> mapToEntityModel(EquipmentModelData<EntityModelLayer> data, LoadedEntityModels models, Function<ModelPart, M> modelPartToModel) { throw new UnsupportedOperationException(); }
}
