package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EquipmentModelData;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

public class ArmorFeatureRenderer<S, M, A> extends FeatureRenderer<S, M> {
	private EquipmentModelData<A> adultEquipmentModel;
	private EquipmentModelData<A> babyEquipmentModel;
	private EquipmentRenderer equipmentRenderer;
	public ArmorFeatureRenderer(FeatureRendererContext<S, M> featureRendererContext, EquipmentModelData<A> equipmentModelData, EquipmentRenderer equipmentRenderer) { throw new UnsupportedOperationException(); }
	public ArmorFeatureRenderer(FeatureRendererContext<S, M> featureRendererContext, EquipmentModelData<A> equipmentModelData, EquipmentModelData<A> equipmentModelData2, EquipmentRenderer equipmentRenderer) { throw new UnsupportedOperationException(); }
	public static boolean hasModel(ItemStack stack, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private static boolean hasModel(EquippableComponent component, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, S bipedEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	private void renderArmor(MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, ItemStack stack, EquipmentSlot slot, int light, S bipedEntityRenderState) { throw new UnsupportedOperationException(); }
	private A getModel(S state, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	private boolean usesInnerModel(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public ArmorFeatureRenderer() {}
}
