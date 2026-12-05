package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;

public class PaintingEntityRenderState extends EntityRenderState {
	public Direction facing;
	public PaintingVariant variant;
	public int[] lightmapCoordinates;
}
