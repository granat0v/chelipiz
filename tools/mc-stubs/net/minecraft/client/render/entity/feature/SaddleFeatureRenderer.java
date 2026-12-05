package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;

public class SaddleFeatureRenderer<S, RM, EM> extends FeatureRenderer<S, RM> {
	private EquipmentRenderer equipmentRenderer;
	private EquipmentModel.LayerType layerType;
	private Function<S, ItemStack> saddleStackGetter;
	private EM adultModel;
	private EM babyModel;
	private int saddleTextureIndex;
	public SaddleFeatureRenderer(FeatureRendererContext<S, RM> context, EquipmentRenderer equipmentRenderer, EquipmentModel.LayerType layerType, Function<S, ItemStack> saddleStackGetter, EM adultModel, EM babyModel, int i) { throw new UnsupportedOperationException(); }
	public SaddleFeatureRenderer(FeatureRendererContext<S, RM> context, EquipmentRenderer equipmentRenderer, EquipmentModel.LayerType layerType, Function<S, ItemStack> function, EM entityModel, EM entityModel2) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, S livingEntityRenderState, float f, float g) { throw new UnsupportedOperationException(); }
	public SaddleFeatureRenderer() {}
}
