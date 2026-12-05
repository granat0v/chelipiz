package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Comparator;
import java.util.Objects;
import java.util.function.Function;

public class SpriteIdentifier {
	public static Comparator<SpriteIdentifier> COMPARATOR;
	private Identifier atlas;
	private Identifier texture;
	private RenderLayer layer;
	public SpriteIdentifier(Identifier atlas, Identifier texture) { throw new UnsupportedOperationException(); }
	public Identifier getAtlasId() { throw new UnsupportedOperationException(); }
	public Identifier getTextureId() { throw new UnsupportedOperationException(); }
	public RenderLayer getRenderLayer(Function<Identifier, RenderLayer> layerFactory) { throw new UnsupportedOperationException(); }
	public VertexConsumer getVertexConsumer(SpriteHolder spriteHolder, VertexConsumerProvider vertexConsumerProvider, Function<Identifier, RenderLayer> layerFactory) { throw new UnsupportedOperationException(); }
	public VertexConsumer getVertexConsumer(SpriteHolder spriteHolder, VertexConsumerProvider vertexConsumerProvider, Function<Identifier, RenderLayer> layerFactory, boolean glint, boolean foil) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public SpriteIdentifier() {}
}
