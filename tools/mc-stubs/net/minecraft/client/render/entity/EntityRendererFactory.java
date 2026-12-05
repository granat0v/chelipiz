package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.equipment.EquipmentModelLoader;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.texture.AtlasManager;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.entity.Entity;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;

public interface EntityRendererFactory<T> {
	EntityRenderer<T, ?> create(EntityRendererFactory.Context ctx);
	public static class Context {
		private EntityRenderManager renderDispatcher;
		private ItemModelManager itemModelManager;
		private MapRenderer mapRenderer;
		private BlockRenderManager blockRenderManager;
		private ResourceManager resourceManager;
		private LoadedEntityModels entityModels;
		private EquipmentModelLoader equipmentModelLoader;
		private TextRenderer textRenderer;
		private EquipmentRenderer equipmentRenderer;
		private AtlasManager spriteHolder;
		private PlayerSkinCache playerSkinCache;
		public Context(EntityRenderManager renderDispatcher, ItemModelManager itemRenderer, MapRenderer mapRenderer, BlockRenderManager blockRenderManager, ResourceManager resourceManager, LoadedEntityModels entityModels, EquipmentModelLoader equipmentModelLoader, AtlasManager atlasManager, TextRenderer textRenderer, PlayerSkinCache playerSkinCache) { throw new UnsupportedOperationException(); }
		public EntityRenderManager getRenderDispatcher() { throw new UnsupportedOperationException(); }
		public ItemModelManager getItemModelManager() { throw new UnsupportedOperationException(); }
		public MapRenderer getMapRenderer() { throw new UnsupportedOperationException(); }
		public BlockRenderManager getBlockRenderManager() { throw new UnsupportedOperationException(); }
		public ResourceManager getResourceManager() { throw new UnsupportedOperationException(); }
		public LoadedEntityModels getEntityModels() { throw new UnsupportedOperationException(); }
		public EquipmentModelLoader getEquipmentModelLoader() { throw new UnsupportedOperationException(); }
		public EquipmentRenderer getEquipmentRenderer() { throw new UnsupportedOperationException(); }
		public SpriteHolder getSpriteHolder() { throw new UnsupportedOperationException(); }
		public SpriteAtlasTexture getSpriteAtlasTexture(Identifier id) { throw new UnsupportedOperationException(); }
		public ModelPart getPart(EntityModelLayer layer) { throw new UnsupportedOperationException(); }
		public TextRenderer getTextRenderer() { throw new UnsupportedOperationException(); }
		public PlayerSkinCache getPlayerSkinCache() { throw new UnsupportedOperationException(); }
		public Context() {}
	}
}
