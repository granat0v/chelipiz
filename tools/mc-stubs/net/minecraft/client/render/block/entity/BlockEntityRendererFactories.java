package net.minecraft.client.render.block.entity;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.registry.Registries;
import java.util.Map;

public class BlockEntityRendererFactories {
	private static Map<BlockEntityType<?>, BlockEntityRendererFactory<?, ?>> FACTORIES;
	public static <T extends BlockEntity, S extends BlockEntityRenderState>void register(BlockEntityType<? extends T> type, BlockEntityRendererFactory<T, S> factory) { throw new UnsupportedOperationException(); }
	public static Map<BlockEntityType<?>, BlockEntityRenderer<?, ?>> reload(BlockEntityRendererFactory.Context args) { throw new UnsupportedOperationException(); }
}
