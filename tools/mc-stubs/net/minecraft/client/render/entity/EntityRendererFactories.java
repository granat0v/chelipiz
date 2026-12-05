package net.minecraft.client.render.entity;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerLikeEntity;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SquidEntityModel;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.registry.Registries;
import org.slf4j.Logger;
import java.util.Map;

public class EntityRendererFactories {
	private static Logger LOGGER;
	private static Map<EntityType<?>, EntityRendererFactory<?>> RENDERER_FACTORIES;
	public static <T extends Entity>void register(EntityType<? extends T> type, EntityRendererFactory<T> factory) { throw new UnsupportedOperationException(); }
	public static Map<EntityType<?>, EntityRenderer<?, ?>> reloadEntityRenderers(EntityRendererFactory.Context ctx) { throw new UnsupportedOperationException(); }
	public static <T extends PlayerLikeEntity & ClientPlayerLikeEntity>Map<PlayerSkinType, PlayerEntityRenderer<T>> reloadPlayerRenderers(EntityRendererFactory.Context ctx) { throw new UnsupportedOperationException(); }
	public static boolean isMissingRendererFactories() { throw new UnsupportedOperationException(); }
}
