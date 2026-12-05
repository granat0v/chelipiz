package net.minecraft.client.render.block.entity;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Supplier;

public class BlockEntityRenderManager implements SynchronousResourceReloader {
	private Map<BlockEntityType<?>, BlockEntityRenderer<?, ?>> renderers;
	private TextRenderer textRenderer;
	private Supplier<LoadedEntityModels> entityModelsGetter;
	private Vec3d cameraPos;
	private BlockRenderManager blockRenderManager;
	private ItemModelManager itemModelManager;
	private ItemRenderer itemRenderer;
	private EntityRenderManager entityRenderDispatcher;
	private SpriteHolder spriteHolder;
	private PlayerSkinCache playerSkinCache;
	public BlockEntityRenderManager(TextRenderer textRenderer, Supplier<LoadedEntityModels> entityModelsGetter, BlockRenderManager blockRenderManager, ItemModelManager itemModelManager, ItemRenderer itemRenderer, EntityRenderManager entityRenderDispatcher, SpriteHolder spriteHolder, PlayerSkinCache playerSkinCache) { throw new UnsupportedOperationException(); }
	public <E extends BlockEntity, S extends BlockEntityRenderState>BlockEntityRenderer<E, S> get(E blockEntity) { throw new UnsupportedOperationException(); }
	public <E extends BlockEntity, S extends BlockEntityRenderState>BlockEntityRenderer<E, S> getByRenderState(S renderState) { throw new UnsupportedOperationException(); }
	public void configure(Camera camera) { throw new UnsupportedOperationException(); }
	public <E extends BlockEntity, S extends BlockEntityRenderState>S getRenderState(E blockEntity, float tickProgress, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay) { throw new UnsupportedOperationException(); }
	public <S extends BlockEntityRenderState>void render(S renderState, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public void reload(ResourceManager manager) { throw new UnsupportedOperationException(); }
	public BlockEntityRenderManager() {}
}
