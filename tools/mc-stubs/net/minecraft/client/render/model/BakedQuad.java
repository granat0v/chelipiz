package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.Direction;
import org.joml.Vector3fc;

public record BakedQuad(Vector3fc position0, Vector3fc position1, Vector3fc position2, Vector3fc position3, long packedUV0, long packedUV1, long packedUV2, long packedUV3, int tintIndex, Direction face, Sprite sprite, boolean shade, int lightEmission) {
	public static int NUM_VERTICES;
	private static int NO_TINT;
	public boolean hasTint() { throw new UnsupportedOperationException(); }
	public Vector3fc getPosition(int index) { throw new UnsupportedOperationException(); }
	public long getTexcoords(int index) { throw new UnsupportedOperationException(); }
}
