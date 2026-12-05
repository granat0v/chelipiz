package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.AffineTransformation;
import net.minecraft.util.math.Direction;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public interface ModelBakeSettings {
	public static final Matrix4fc TRANSFORM_NONE = null;
	default AffineTransformation getRotation() { throw new UnsupportedOperationException(); }
	default Matrix4fc forward(Direction facing) { throw new UnsupportedOperationException(); }
	default Matrix4fc reverse(Direction facing) { throw new UnsupportedOperationException(); }
}
