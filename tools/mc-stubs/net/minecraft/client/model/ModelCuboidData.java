package net.minecraft.client.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.math.Direction;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public final class ModelCuboidData {
	private String name;
	private Vector3fc offset;
	private Vector3fc dimensions;
	private Dilation extraSize;
	private boolean mirror;
	private Vector2f textureUV;
	private Vector2f textureScale;
	private Set<Direction> directions;
	public ModelCuboidData(String name, float textureX, float textureY, float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ, Dilation extra, boolean mirror, float textureScaleX, float textureScaleY, Set<Direction> directions) { throw new UnsupportedOperationException(); }
	public ModelPart.Cuboid createCuboid(int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
	public ModelCuboidData() {}
}
