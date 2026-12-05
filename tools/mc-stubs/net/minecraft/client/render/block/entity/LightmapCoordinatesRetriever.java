package net.minecraft.client.render.block.entity;

import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.DoubleBlockProperties;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;

public class LightmapCoordinatesRetriever<S> implements DoubleBlockProperties.PropertyRetriever<S, Int2IntFunction> {
	public Int2IntFunction getFromBoth(S blockEntity, S blockEntity2) { throw new UnsupportedOperationException(); }
	public Int2IntFunction getFrom(S blockEntity) { throw new UnsupportedOperationException(); }
	public Int2IntFunction getFallback() { throw new UnsupportedOperationException(); }
}
