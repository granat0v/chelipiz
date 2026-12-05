package com.mojang.blaze3d.buffers;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;
import net.minecraft.util.math.MathHelper;
import org.joml.*;
import org.lwjgl.system.MemoryStack;
import java.nio.ByteBuffer;

public class Std140Builder {
	private static int ALIGN_FLOAT;
	private static int ALIGN_VEC2;
	private static int ALIGN_VEC3_VEC4;
	private static int VEC2_BYTE_SIZE;
	private static int VEC3_PADDING;
	private static int VEC3_TOTAL_SIZE;
	private static int VEC4_BYTE_SIZE;
	private static int MAT4_BYTE_SIZE;
	private ByteBuffer buffer;
	private int start;
	public Std140Builder(ByteBuffer buffer) { throw new UnsupportedOperationException(); }
	public static Std140Builder intoBuffer(ByteBuffer buffer) { throw new UnsupportedOperationException(); }
	public static Std140Builder onStack(MemoryStack stack, int size) { throw new UnsupportedOperationException(); }
	public ByteBuffer get() { throw new UnsupportedOperationException(); }
	public Std140Builder align(int alignedSize) { throw new UnsupportedOperationException(); }
	public Std140Builder putFloat(float value) { throw new UnsupportedOperationException(); }
	public Std140Builder putInt(int value) { throw new UnsupportedOperationException(); }
	public Std140Builder putVec2(float x, float y) { throw new UnsupportedOperationException(); }
	public Std140Builder putVec2(Vector2fc vec) { throw new UnsupportedOperationException(); }
	public Std140Builder putIVec2(int x, int y) { throw new UnsupportedOperationException(); }
	public Std140Builder putIVec2(Vector2ic vec) { throw new UnsupportedOperationException(); }
	public Std140Builder putVec3(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public Std140Builder putVec3(Vector3fc vec) { throw new UnsupportedOperationException(); }
	public Std140Builder putIVec3(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public Std140Builder putIVec3(Vector3ic vec) { throw new UnsupportedOperationException(); }
	public Std140Builder putVec4(float x, float y, float z, float w) { throw new UnsupportedOperationException(); }
	public Std140Builder putVec4(Vector4fc vec) { throw new UnsupportedOperationException(); }
	public Std140Builder putIVec4(int x, int y, int z, int w) { throw new UnsupportedOperationException(); }
	public Std140Builder putIVec4(Vector4ic vec) { throw new UnsupportedOperationException(); }
	public Std140Builder putMat4f(Matrix4fc matrix) { throw new UnsupportedOperationException(); }
	public Std140Builder() {}
}
