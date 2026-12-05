package com.mojang.blaze3d.buffers;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;
import net.minecraft.util.math.MathHelper;

public class Std140SizeCalculator {
	private static int ALIGN_FLOAT;
	private static int ALIGN_VEC2;
	private static int ALIGN_VEC3_VEC4;
	private static int SIZE_FLOAT_INT;
	private static int SIZE_VEC2;
	private static int SIZE_VEC3;
	private static int SIZE_VEC4;
	private static int SIZE_MAT4;
	private int size;
	public int get() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator align(int alignedSize) { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putFloat() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putInt() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putVec2() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putIVec2() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putVec3() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putIVec3() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putVec4() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putIVec4() { throw new UnsupportedOperationException(); }
	public Std140SizeCalculator putMat4f() { throw new UnsupportedOperationException(); }
}
