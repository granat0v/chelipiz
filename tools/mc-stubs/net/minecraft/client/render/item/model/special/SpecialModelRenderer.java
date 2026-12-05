package net.minecraft.client.render.item.model.special;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public interface SpecialModelRenderer<T> {
	void render(T data, ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int seed);
	void collectVertices(Consumer<Vector3fc> consumer);
	T getData(ItemStack stack);
	interface BakeContext {
		LoadedEntityModels entityModelSet();
		SpriteHolder spriteHolder();
		PlayerSkinCache playerSkinRenderCache();
		record Simple(LoadedEntityModels entityModelSet, SpriteHolder spriteHolder, PlayerSkinCache playerSkinRenderCache) implements SpecialModelRenderer.BakeContext {
		}
	}
	interface Unbaked {
		SpecialModelRenderer<?> bake(SpecialModelRenderer.BakeContext context);
		MapCodec<? extends SpecialModelRenderer.Unbaked> getCodec();
	}
}
