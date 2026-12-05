package net.minecraft.client.render.entity.equipment;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.trim.ArmorTrim;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class EquipmentRenderer {
	private static int FIRST_LAYER_INDEX;
	private EquipmentModelLoader equipmentModelLoader;
	private Function<EquipmentRenderer.LayerTextureKey, Identifier> layerTextures;
	private Function<EquipmentRenderer.TrimSpriteKey, Sprite> trimSprites;
	public EquipmentRenderer(EquipmentModelLoader equipmentModelLoader, SpriteAtlasTexture armorTrimsAtlas) { throw new UnsupportedOperationException(); }
	public <S>void render(EquipmentModel.LayerType layerType, RegistryKey<EquipmentAsset> assetKey, Model<? super S> model, S object, ItemStack itemStack, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, int j) { throw new UnsupportedOperationException(); }
	public <S>void render(EquipmentModel.LayerType layerType, RegistryKey<EquipmentAsset> assetKey, Model<? super S> model, S object, ItemStack itemStack, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int i, Identifier identifier, int j, int k) { throw new UnsupportedOperationException(); }
	private static int getDyeColor(EquipmentModel.Layer layer, int dyeColor) { throw new UnsupportedOperationException(); }
	record LayerTextureKey(EquipmentModel.LayerType layerType, EquipmentModel.Layer layer) {
	}
	record TrimSpriteKey(ArmorTrim trim, EquipmentModel.LayerType layerType, RegistryKey<EquipmentAsset> equipmentAssetId) {
		public Identifier getTexture() { throw new UnsupportedOperationException(); }
	}
	public EquipmentRenderer() {}
}
