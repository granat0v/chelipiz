package net.minecraft.client.render.chunk;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class NormalizedRelativePos {
	private int x;
	private int y;
	private int z;
	public static NormalizedRelativePos of(Vec3d cameraPos, long sectionPos) { throw new UnsupportedOperationException(); }
	public NormalizedRelativePos with(Vec3d cameraPos, long sectionPos) { throw new UnsupportedOperationException(); }
	private static int normalize(double cameraCoord, int sectionCoord) { throw new UnsupportedOperationException(); }
	public boolean isOnCameraAxis() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
}
