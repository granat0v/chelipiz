package net.minecraft.client.model;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Direction;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class ModelPartBuilder {
	private static Set<Direction> ALL_DIRECTIONS;
	private List<ModelCuboidData> cuboidData;
	private int textureX;
	private int textureY;
	private boolean mirror;
	public ModelPartBuilder uv(int textureX, int textureY) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder mirrored() { throw new UnsupportedOperationException(); }
	public ModelPartBuilder mirrored(boolean mirror) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(String name, float offsetX, float offsetY, float offsetZ, int sizeX, int sizeY, int sizeZ, Dilation extra, int textureX, int textureY) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(String name, float offsetX, float offsetY, float offsetZ, int sizeX, int sizeY, int sizeZ, int textureX, int textureY) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ, Set<Direction> directions) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(String name, float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(String name, float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ, Dilation extra) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ, boolean mirror) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ, Dilation extra, float textureScaleX, float textureScaleY) { throw new UnsupportedOperationException(); }
	public ModelPartBuilder cuboid(float offsetX, float offsetY, float offsetZ, float sizeX, float sizeY, float sizeZ, Dilation extra) { throw new UnsupportedOperationException(); }
	public List<ModelCuboidData> build() { throw new UnsupportedOperationException(); }
	public static ModelPartBuilder create() { throw new UnsupportedOperationException(); }
}
