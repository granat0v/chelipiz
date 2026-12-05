package net.minecraft.util.math;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import org.apache.commons.lang3.tuple.Triple;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public final class AffineTransformation {
	public static Codec<AffineTransformation> CODEC;
	public static Codec<AffineTransformation> ANY_CODEC;
	private static AffineTransformation IDENTITY;
	private Matrix4fc matrix;
	private boolean initialized;
	private Vector3fc translation;
	private Quaternionfc leftRotation;
	private Vector3fc scale;
	private Quaternionfc rightRotation;
	public AffineTransformation(Matrix4fc matrix) { throw new UnsupportedOperationException(); }
	public AffineTransformation(Vector3fc translation, Quaternionfc leftRotation, Vector3fc scale, Quaternionfc rightRotation) { throw new UnsupportedOperationException(); }
	public static AffineTransformation identity() { throw new UnsupportedOperationException(); }
	public AffineTransformation multiply(AffineTransformation other) { throw new UnsupportedOperationException(); }
	public AffineTransformation invert() { throw new UnsupportedOperationException(); }
	public AffineTransformation interpolate(AffineTransformation target, float factor) { throw new UnsupportedOperationException(); }
	public Matrix4fc getMatrix() { throw new UnsupportedOperationException(); }
	public Matrix4f copyMatrix() { throw new UnsupportedOperationException(); }
	public Vector3fc getTranslation() { throw new UnsupportedOperationException(); }
	public Quaternionfc getLeftRotation() { throw new UnsupportedOperationException(); }
	public Vector3fc getScale() { throw new UnsupportedOperationException(); }
	public Quaternionfc getRightRotation() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	private void ensureInitialized() { throw new UnsupportedOperationException(); }
	private static Matrix4f buildMatrix(Vector3fc translation, Quaternionfc leftRotation, Vector3fc scale, Quaternionfc rightRotation) { throw new UnsupportedOperationException(); }
	public AffineTransformation() {}
}
