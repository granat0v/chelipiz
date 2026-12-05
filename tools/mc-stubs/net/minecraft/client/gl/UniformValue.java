package net.minecraft.client.gl;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import org.joml.*;

public interface UniformValue {
	public static final Codec<UniformValue> CODEC = null;
	void write(Std140Builder builder);
	void addSize(Std140SizeCalculator calculator);
	Type getType();
	public record FloatValue(float value) implements UniformValue {
		public static Codec<FloatValue> CODEC;
		public void write(Std140Builder builder) { throw new UnsupportedOperationException(); }
		public void addSize(Std140SizeCalculator calculator) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	public record IntValue(int value) implements UniformValue {
		public static Codec<IntValue> CODEC;
		public void write(Std140Builder builder) { throw new UnsupportedOperationException(); }
		public void addSize(Std140SizeCalculator calculator) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	public record Matrix4fValue(Matrix4fc value) implements UniformValue {
		public static Codec<Matrix4fValue> CODEC;
		public void write(Std140Builder builder) { throw new UnsupportedOperationException(); }
		public void addSize(Std140SizeCalculator calculator) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	public record Vec2fValue(Vector2fc value) implements UniformValue {
		public static Codec<Vec2fValue> CODEC;
		public void write(Std140Builder builder) { throw new UnsupportedOperationException(); }
		public void addSize(Std140SizeCalculator calculator) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	public record Vec3fValue(Vector3fc value) implements UniformValue {
		public static Codec<Vec3fValue> CODEC;
		public void write(Std140Builder builder) { throw new UnsupportedOperationException(); }
		public void addSize(Std140SizeCalculator calculator) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	public record Vec3iValue(Vector3ic value) implements UniformValue {
		public static Codec<Vec3iValue> CODEC;
		public void write(Std140Builder builder) { throw new UnsupportedOperationException(); }
		public void addSize(Std140SizeCalculator calculator) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	public record Vec4fValue(Vector4fc value) implements UniformValue {
		public static Codec<Vec4fValue> CODEC;
		public void write(Std140Builder builder) { throw new UnsupportedOperationException(); }
		public void addSize(Std140SizeCalculator calculator) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	public enum Type implements StringIdentifiable {
		INT, IVEC3, FLOAT, VEC2, VEC3, VEC4, MATRIX4X4;
		Type() {}
		public static StringIdentifiable.EnumCodec<Type> CODEC;
		private String name;
		public MapCodec<? extends UniformValue> mapCodec;
		Type(String name, Codec<? extends UniformValue> codec) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
